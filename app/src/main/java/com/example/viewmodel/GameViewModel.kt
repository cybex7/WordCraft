package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.core.AudioFeedbackManager
import com.example.data.local.LevelProgressEntity
import com.example.data.local.UserPreferences
import com.example.data.model.GridCellCoord
import com.example.data.model.LanguageOption
import com.example.data.model.LevelCatalog
import com.example.data.model.LexiconCatalog
import com.example.data.model.PuzzleLevel
import com.example.data.model.TranslatedWordData
import com.example.data.model.VocabularyStatus
import com.example.data.model.WordEntry
import com.example.data.repository.TranslationRepository
import com.example.data.repository.TranslationResult
import com.example.data.repository.WordCraftRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface TranslationUiState {
    data object Idle : TranslationUiState
    data object Loading : TranslationUiState
    data class Success(val data: TranslatedWordData, val isVisible: Boolean = true) : TranslationUiState
    data class Error(val message: String) : TranslationUiState
}

data class ActiveVocabCard(
    val entry: WordEntry,
    val savedStatus: VocabularyStatus? = null,
    val isNewlyDiscovered: Boolean = true,
    val translationState: TranslationUiState = TranslationUiState.Idle
)

enum class FeedbackTone {
    SUCCESS,
    BONUS,
    INFO,
    ERROR
}

data class FeedbackBanner(
    val message: String,
    val tone: FeedbackTone,
    val id: Long = System.nanoTime()
)

data class GameUiState(
    val level: PuzzleLevel = LevelCatalog.levelByNumber(1),
    val wheelLetters: List<Char> = LevelCatalog.levelByNumber(1).wheelLetters,
    val foundWords: Set<String> = emptySet(),
    val bonusWordsFound: Set<String> = emptySet(),
    val revealedCells: Set<GridCellCoord> = emptySet(),
    val recentlySolvedWord: String? = null,
    val activeVocabCard: ActiveVocabCard? = null,
    val showLevelComplete: Boolean = false,
    val invalidShakeTrigger: Int = 0,
    val feedback: FeedbackBanner? = null,
    val preferences: UserPreferences = UserPreferences(),
    val learningWordsCount: Int = 0,
    val vocabStatusByWord: Map<String, VocabularyStatus> = emptyMap()
) {
    val isAllWordsFound: Boolean
        get() = level.placedWords.all { it.word in foundWords }

    val hasNextLevel: Boolean
        get() = level.levelNumber < LevelCatalog.levels.size

    companion object {
        const val HINT_COST = 15
        const val WORD_REWARD = 10
        const val BONUS_REWARD = 5
        const val LEVEL_REWARD = 30
    }
}

class GameViewModel(
    private val repository: WordCraftRepository,
    private val translationRepository: TranslationRepository,
    private val audioManager: AudioFeedbackManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    private var levelObserverJob: Job? = null
    private var bannerClearJob: Job? = null
    private var translationJob: Job? = null
    private var pendingLevelCompleteAfterCard = false

    init {
        viewModelScope.launch {
            repository.preferencesFlow.collect { prefs ->
                _uiState.update { state ->
                    // Reset cached translation state in active card if user changed language
                    val updatedCard = state.activeVocabCard?.let { card ->
                        val currentTranslation = card.translationState
                        if (currentTranslation is TranslationUiState.Success &&
                            currentTranslation.data.languageCode != prefs.nativeLanguageCode
                        ) {
                            card.copy(translationState = TranslationUiState.Idle)
                        } else {
                            card
                        }
                    }
                    state.copy(preferences = prefs, activeVocabCard = updatedCard)
                }
            }
        }

        viewModelScope.launch {
            repository.allVocabularyFlow.collect { allVocab ->
                val statusMap = allVocab.associate { entity ->
                    val status = if (entity.status == VocabularyStatus.LEARNED.name) {
                        VocabularyStatus.LEARNED
                    } else {
                        VocabularyStatus.LEARNING
                    }
                    entity.word.uppercase() to status
                }
                val learningCount = statusMap.values.count { it == VocabularyStatus.LEARNING }
                _uiState.update { state ->
                    val updatedCard = state.activeVocabCard?.let { card ->
                        card.copy(savedStatus = statusMap[card.entry.word.uppercase()])
                    }
                    state.copy(
                        learningWordsCount = learningCount,
                        vocabStatusByWord = statusMap,
                        activeVocabCard = updatedCard
                    )
                }
            }
        }
    }

    fun loadLevel(levelNumber: Int) {
        val level = LevelCatalog.levelByNumber(levelNumber)
        pendingLevelCompleteAfterCard = false
        translationJob?.cancel()

        _uiState.update {
            it.copy(
                level = level,
                wheelLetters = level.wheelLetters,
                foundWords = emptySet(),
                bonusWordsFound = emptySet(),
                revealedCells = emptySet(),
                recentlySolvedWord = null,
                activeVocabCard = null,
                showLevelComplete = false,
                feedback = null
            )
        }

        viewModelScope.launch {
            repository.setLastPlayedLevel(level.levelNumber)
        }

        levelObserverJob?.cancel()
        levelObserverJob = viewModelScope.launch {
            repository.observeLevelProgress(level.levelNumber).collect { progress ->
                if (progress != null) {
                    val found = progress.foundWordsSet()
                    val bonus = progress.bonusWordsSet()
                    val revealed = progress.revealedCellsSet()
                        .mapNotNull { GridCellCoord.fromKey(it) }
                        .toSet()
                    _uiState.update { current ->
                        current.copy(
                            foundWords = found,
                            bonusWordsFound = bonus,
                            revealedCells = revealed
                        )
                    }
                }
            }
        }
    }

    fun onLetterSelected(stepIndex: Int) {
        audioManager.playLetterSelect(stepIndex, _uiState.value.preferences.soundEnabled)
    }

    fun submitSwipedWord(rawWord: String) {
        val candidate = rawWord.trim().uppercase()
        if (candidate.length < 3) {
            return
        }

        val state = _uiState.value
        val level = state.level
        val soundEnabled = state.preferences.soundEnabled
        val matchedPlaced = level.placedWords.firstOrNull { it.word == candidate }

        when {
            matchedPlaced != null && candidate !in state.foundWords -> {
                onWordSolved(candidate)
            }
            matchedPlaced != null && candidate in state.foundWords -> {
                audioManager.playShuffle(soundEnabled)
                showFeedback("Already discovered — tap it on the grid to review!", FeedbackTone.INFO)
            }
            candidate in level.bonusWords && candidate !in state.bonusWordsFound -> {
                audioManager.playBonusWord(soundEnabled)
                val updatedBonus = state.bonusWordsFound + candidate
                persistProgress(
                    level = level,
                    foundWords = state.foundWords,
                    bonusWords = updatedBonus,
                    revealedCells = state.revealedCells
                )
                viewModelScope.launch {
                    repository.adjustSparks(GameUiState.BONUS_REWARD)
                }
                showFeedback("Bonus word \"$candidate\"! +${GameUiState.BONUS_REWARD} Sparks", FeedbackTone.BONUS)
            }
            candidate in state.bonusWordsFound -> {
                showFeedback("Bonus word already collected!", FeedbackTone.INFO)
            }
            else -> {
                audioManager.playInvalidWord(soundEnabled)
                _uiState.update { it.copy(invalidShakeTrigger = it.invalidShakeTrigger + 1) }
                showFeedback("\"$candidate\" isn't on this board", FeedbackTone.ERROR)
            }
        }
    }

    private fun onWordSolved(word: String) {
        val state = _uiState.value
        val level = state.level
        val soundEnabled = state.preferences.soundEnabled

        val updatedFound = state.foundWords + word
        val allComplete = level.placedWords.all { it.word in updatedFound }
        val wasAlreadyCompleted = level.placedWords.all { it.word in state.foundWords }

        audioManager.playWordFound(soundEnabled)

        persistProgress(
            level = level,
            foundWords = updatedFound,
            bonusWords = state.bonusWordsFound,
            revealedCells = state.revealedCells
        )

        viewModelScope.launch {
            val reward = GameUiState.WORD_REWARD + if (allComplete && !wasAlreadyCompleted) GameUiState.LEVEL_REWARD else 0
            repository.adjustSparks(reward)
        }

        val entry = LexiconCatalog.get(word)
        val existingStatus = state.vocabStatusByWord[word]
        pendingLevelCompleteAfterCard = allComplete

        _uiState.update {
            it.copy(
                foundWords = updatedFound,
                recentlySolvedWord = word,
                activeVocabCard = ActiveVocabCard(
                    entry = entry,
                    savedStatus = existingStatus,
                    isNewlyDiscovered = true,
                    translationState = TranslationUiState.Idle
                )
            )
        }
    }

    fun onGridCellTapped(coord: GridCellCoord) {
        val state = _uiState.value
        val wordsHere = state.level.wordsAt(coord)
        val solvedWord = wordsHere.firstOrNull { it.word in state.foundWords }?.word ?: return
        val entry = LexiconCatalog.get(solvedWord)
        translationJob?.cancel()
        _uiState.update {
            it.copy(
                activeVocabCard = ActiveVocabCard(
                    entry = entry,
                    savedStatus = state.vocabStatusByWord[solvedWord],
                    isNewlyDiscovered = false,
                    translationState = TranslationUiState.Idle
                )
            )
        }
    }

    fun shuffleWheel() {
        val state = _uiState.value
        audioManager.playShuffle(state.preferences.soundEnabled)
        val current = state.wheelLetters
        if (current.size <= 1) return
        var shuffled = current.shuffled()
        var attempts = 0
        while (shuffled == current && attempts < 6) {
            shuffled = current.shuffled()
            attempts++
        }
        _uiState.update { it.copy(wheelLetters = shuffled) }
    }

    fun useHint() {
        val state = _uiState.value
        val level = state.level
        if (state.isAllWordsFound) {
            showFeedback("All words on this board are already solved!", FeedbackTone.INFO)
            return
        }
        if (state.preferences.sparksBalance < GameUiState.HINT_COST) {
            showFeedback("Need ${GameUiState.HINT_COST} Sparks for a hint — find words or bonus words to earn more!", FeedbackTone.INFO)
            return
        }

        val solvedCoords = level.placedWords
            .filter { it.word in state.foundWords }
            .flatMap { it.cells().map { pair -> pair.first } }
            .toSet()

        val candidateCoords = level.placedWords
            .filter { it.word !in state.foundWords }
            .flatMap { it.cells().map { pair -> pair.first } }
            .distinct()
            .filter { it !in solvedCoords && it !in state.revealedCells }

        val targetCoord = candidateCoords.randomOrNull() ?: return
        val updatedRevealed = state.revealedCells + targetCoord

        // Check if revealing this tile completes any remaining word
        val newlyCompletedWords = level.placedWords
            .filter { it.word !in state.foundWords }
            .filter { pw ->
                pw.cells().all { (c, _) -> c in solvedCoords || c in updatedRevealed }
            }
            .map { it.word }

        viewModelScope.launch {
            repository.adjustSparks(-GameUiState.HINT_COST)
        }

        if (newlyCompletedWords.isNotEmpty()) {
            val updatedFound = state.foundWords + newlyCompletedWords
            val allComplete = level.placedWords.all { it.word in updatedFound }
            audioManager.playWordFound(state.preferences.soundEnabled)
            persistProgress(level, updatedFound, state.bonusWordsFound, updatedRevealed)
            if (allComplete) {
                viewModelScope.launch { repository.adjustSparks(GameUiState.LEVEL_REWARD) }
            }
            val firstWord = newlyCompletedWords.first()
            pendingLevelCompleteAfterCard = allComplete
            _uiState.update {
                it.copy(
                    foundWords = updatedFound,
                    revealedCells = updatedRevealed,
                    recentlySolvedWord = firstWord,
                    activeVocabCard = ActiveVocabCard(
                        entry = LexiconCatalog.get(firstWord),
                        savedStatus = state.vocabStatusByWord[firstWord],
                        isNewlyDiscovered = true,
                        translationState = TranslationUiState.Idle
                    )
                )
            }
        } else {
            audioManager.playShuffle(state.preferences.soundEnabled)
            persistProgress(level, state.foundWords, state.bonusWordsFound, updatedRevealed)
            _uiState.update { it.copy(revealedCells = updatedRevealed) }
            showFeedback("Revealed a letter! (-${GameUiState.HINT_COST} Sparks)", FeedbackTone.INFO)
        }
    }

    fun markActiveWordAsKnown() {
        val card = _uiState.value.activeVocabCard ?: return
        val levelNum = _uiState.value.level.levelNumber
        viewModelScope.launch {
            repository.saveVocabularyWord(card.entry.word, VocabularyStatus.LEARNED, levelNum)
        }
        closeActiveCardAndCheckCompletion("Added \"${card.entry.word}\" to Learned Words")
    }

    fun saveActiveWordToLearn() {
        val card = _uiState.value.activeVocabCard ?: return
        val levelNum = _uiState.value.level.levelNumber
        viewModelScope.launch {
            repository.saveVocabularyWord(card.entry.word, VocabularyStatus.LEARNING, levelNum)
        }
        closeActiveCardAndCheckCompletion("Saved \"${card.entry.word}\" to Currently Learning")
    }

    fun dismissActiveVocabCard() {
        closeActiveCardAndCheckCompletion(null)
    }

    private fun closeActiveCardAndCheckCompletion(toastMessage: String?) {
        translationJob?.cancel()
        val shouldShowComplete = pendingLevelCompleteAfterCard && _uiState.value.isAllWordsFound
        pendingLevelCompleteAfterCard = false

        _uiState.update {
            it.copy(
                activeVocabCard = null,
                showLevelComplete = shouldShowComplete
            )
        }

        if (shouldShowComplete) {
            audioManager.playLevelComplete(_uiState.value.preferences.soundEnabled)
        } else if (toastMessage != null) {
            showFeedback(toastMessage, FeedbackTone.SUCCESS)
        }
    }

    fun dismissLevelComplete() {
        _uiState.update { it.copy(showLevelComplete = false) }
    }

    fun pronounceWord(word: String) {
        audioManager.speakEnglish(word)
    }

    fun toggleTranslation() {
        val card = _uiState.value.activeVocabCard ?: return
        val targetLang: LanguageOption = _uiState.value.preferences.nativeLanguage

        when (val current = card.translationState) {
            is TranslationUiState.Success -> {
                _uiState.update { state ->
                    state.copy(
                        activeVocabCard = state.activeVocabCard?.copy(
                            translationState = current.copy(isVisible = !current.isVisible)
                        )
                    )
                }
            }
            is TranslationUiState.Loading -> return
            is TranslationUiState.Idle, is TranslationUiState.Error -> {
                translationJob?.cancel()
                translationJob = viewModelScope.launch {
                    _uiState.update { state ->
                        state.copy(
                            activeVocabCard = state.activeVocabCard?.copy(
                                translationState = TranslationUiState.Loading
                            )
                        )
                    }
                    when (val result = translationRepository.translateWord(card.entry, targetLang)) {
                        is TranslationResult.Success -> {
                            _uiState.update { state ->
                                if (state.activeVocabCard?.entry?.word == card.entry.word) {
                                    state.copy(
                                        activeVocabCard = state.activeVocabCard.copy(
                                            translationState = TranslationUiState.Success(result.data, isVisible = true)
                                        )
                                    )
                                } else state
                            }
                        }
                        is TranslationResult.Error -> {
                            _uiState.update { state ->
                                if (state.activeVocabCard?.entry?.word == card.entry.word) {
                                    state.copy(
                                        activeVocabCard = state.activeVocabCard.copy(
                                            translationState = TranslationUiState.Error(result.message)
                                        )
                                    )
                                } else state
                            }
                        }
                    }
                }
            }
        }
    }

    private fun persistProgress(
        level: PuzzleLevel,
        foundWords: Set<String>,
        bonusWords: Set<String>,
        revealedCells: Set<GridCellCoord>
    ) {
        viewModelScope.launch {
            val isCompleted = level.placedWords.all { it.word in foundWords }
            val existing = repository.getLevelProgressOnce(level.levelNumber)
            repository.saveLevelProgress(
                LevelProgressEntity(
                    levelNumber = level.levelNumber,
                    foundWordsCsv = LevelProgressEntity.toCsv(foundWords),
                    bonusWordsCsv = LevelProgressEntity.toCsv(bonusWords),
                    revealedCellsCsv = LevelProgressEntity.toCsv(revealedCells.map { it.toKey() }.toSet()),
                    isCompleted = isCompleted || (existing?.isCompleted == true),
                    updatedAt = System.currentTimeMillis()
                )
            )
        }
    }

    private fun showFeedback(message: String, tone: FeedbackTone) {
        _uiState.update { it.copy(feedback = FeedbackBanner(message, tone)) }
        bannerClearJob?.cancel()
        bannerClearJob = viewModelScope.launch {
            delay(2_400L)
            _uiState.update { it.copy(feedback = null) }
        }
    }

    class Factory(
        private val repository: WordCraftRepository,
        private val translationRepository: TranslationRepository,
        private val audioManager: AudioFeedbackManager
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return GameViewModel(repository, translationRepository, audioManager) as T
        }
    }
}
