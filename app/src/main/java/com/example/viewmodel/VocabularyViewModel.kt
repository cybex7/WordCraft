package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.core.AudioFeedbackManager
import com.example.data.local.UserPreferences
import com.example.data.local.UserVocabularyEntity
import com.example.data.model.LexiconCatalog
import com.example.data.model.VocabularyStatus
import com.example.data.model.WordEntry
import com.example.data.repository.TranslationRepository
import com.example.data.repository.TranslationResult
import com.example.data.repository.WordCraftRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class VocabListItem(
    val entity: UserVocabularyEntity,
    val entry: WordEntry
)

data class FlashcardSession(
    val cards: List<WordEntry>,
    val currentIndex: Int = 0,
    val isFlipped: Boolean = false,
    val promotedToLearned: Set<String> = emptySet(),
    val reviewedCount: Int = 0,
    val isCompleted: Boolean = false,
    val translationState: TranslationUiState = TranslationUiState.Idle
) {
    val currentCard: WordEntry?
        get() = cards.getOrNull(currentIndex)
}

data class QuizQuestion(
    val targetEntry: WordEntry,
    val promptIsDefinition: Boolean,
    val promptText: String,
    val options: List<String>,
    val correctOptionIndex: Int
)

data class QuizSession(
    val questions: List<QuizQuestion>,
    val currentIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val correctWords: Set<String> = emptySet(),
    val score: Int = 0,
    val isFinished: Boolean = false,
    val promotedAllCorrect: Boolean = false
) {
    val currentQuestion: QuizQuestion?
        get() = questions.getOrNull(currentIndex)
}

data class VocabularyUiState(
    val learningItems: List<VocabListItem> = emptyList(),
    val learnedItems: List<VocabListItem> = emptyList(),
    val selectedTabIndex: Int = 0, // 0 = Currently Learning, 1 = Learned Words
    val searchQuery: String = "",
    val preferences: UserPreferences = UserPreferences(),
    val inspectedCard: ActiveVocabCard? = null,
    val flashcardSession: FlashcardSession? = null,
    val quizSession: QuizSession? = null
) {
    val filteredLearning: List<VocabListItem>
        get() = filterItems(learningItems, searchQuery)

    val filteredLearned: List<VocabListItem>
        get() = filterItems(learnedItems, searchQuery)

    private fun filterItems(items: List<VocabListItem>, query: String): List<VocabListItem> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return items
        return items.filter { item ->
            item.entry.word.lowercase().contains(q) ||
                item.entry.definition.lowercase().contains(q) ||
                item.entry.cefrLevel.lowercase().contains(q)
        }
    }
}

class VocabularyViewModel(
    private val repository: WordCraftRepository,
    private val translationRepository: TranslationRepository,
    private val audioManager: AudioFeedbackManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(VocabularyUiState())
    val uiState: StateFlow<VocabularyUiState> = _uiState.asStateFlow()

    private var translationJob: Job? = null

    init {
        viewModelScope.launch {
            combine(
                repository.learningVocabularyFlow,
                repository.learnedVocabularyFlow,
                repository.preferencesFlow
            ) { learning, learned, prefs ->
                Triple(learning, learned, prefs)
            }.collect { (learning, learned, prefs) ->
                val learningItems = learning.map { VocabListItem(it, LexiconCatalog.get(it.word)) }
                val learnedItems = learned.map { VocabListItem(it, LexiconCatalog.get(it.word)) }
                _uiState.update { state ->
                    state.copy(
                        learningItems = learningItems,
                        learnedItems = learnedItems,
                        preferences = prefs
                    )
                }
            }
        }
    }

    fun selectTab(index: Int) {
        _uiState.update { it.copy(selectedTabIndex = index) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun pronounceWord(word: String) {
        audioManager.speakEnglish(word)
    }

    fun openWordDetail(item: VocabListItem) {
        translationJob?.cancel()
        val status = if (item.entity.status == VocabularyStatus.LEARNED.name) {
            VocabularyStatus.LEARNED
        } else {
            VocabularyStatus.LEARNING
        }
        _uiState.update {
            it.copy(
                inspectedCard = ActiveVocabCard(
                    entry = item.entry,
                    savedStatus = status,
                    isNewlyDiscovered = false,
                    translationState = TranslationUiState.Idle
                )
            )
        }
    }

    fun dismissWordDetail() {
        translationJob?.cancel()
        _uiState.update { it.copy(inspectedCard = null) }
    }

    fun moveWordStatus(word: String, newStatus: VocabularyStatus) {
        viewModelScope.launch {
            repository.updateVocabularyStatus(word, newStatus)
        }
        _uiState.update { state ->
            val updatedInspected = state.inspectedCard?.let { card ->
                if (card.entry.word.equals(word, ignoreCase = true)) {
                    card.copy(savedStatus = newStatus)
                } else card
            }
            state.copy(inspectedCard = updatedInspected)
        }
    }

    fun removeWord(word: String) {
        viewModelScope.launch {
            repository.deleteVocabularyWord(word)
        }
        _uiState.update { state ->
            if (state.inspectedCard?.entry?.word.equals(word, ignoreCase = true)) {
                state.copy(inspectedCard = null)
            } else state
        }
    }

    fun toggleDetailTranslation() {
        val card = _uiState.value.inspectedCard ?: return
        val targetLang = _uiState.value.preferences.nativeLanguage
        when (val current = card.translationState) {
            is TranslationUiState.Success -> {
                _uiState.update { state ->
                    state.copy(
                        inspectedCard = state.inspectedCard?.copy(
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
                            inspectedCard = state.inspectedCard?.copy(
                                translationState = TranslationUiState.Loading
                            )
                        )
                    }
                    when (val result = translationRepository.translateWord(card.entry, targetLang)) {
                        is TranslationResult.Success -> {
                            _uiState.update { state ->
                                if (state.inspectedCard?.entry?.word == card.entry.word) {
                                    state.copy(
                                        inspectedCard = state.inspectedCard.copy(
                                            translationState = TranslationUiState.Success(result.data, isVisible = true)
                                        )
                                    )
                                } else state
                            }
                        }
                        is TranslationResult.Error -> {
                            _uiState.update { state ->
                                if (state.inspectedCard?.entry?.word == card.entry.word) {
                                    state.copy(
                                        inspectedCard = state.inspectedCard.copy(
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

    // ==================== FLIP FLASHCARDS MODE ====================

    fun startFlashcards() {
        val learningEntries = _uiState.value.learningItems.map { it.entry }.shuffled()
        if (learningEntries.isEmpty()) return
        translationJob?.cancel()
        _uiState.update {
            it.copy(
                flashcardSession = FlashcardSession(cards = learningEntries)
            )
        }
    }

    fun flipFlashcard() {
        _uiState.update { state ->
            val session = state.flashcardSession ?: return@update state
            state.copy(flashcardSession = session.copy(isFlipped = !session.isFlipped))
        }
    }

    fun flashcardKeepLearning() {
        advanceFlashcard(promoteToLearned = false)
    }

    fun flashcardMarkLearned() {
        val current = _uiState.value.flashcardSession?.currentCard ?: return
        viewModelScope.launch {
            repository.updateVocabularyStatus(current.word, VocabularyStatus.LEARNED)
        }
        audioManager.playWordFound(_uiState.value.preferences.soundEnabled)
        advanceFlashcard(promoteToLearned = true)
    }

    private fun advanceFlashcard(promoteToLearned: Boolean) {
        translationJob?.cancel()
        _uiState.update { state ->
            val session = state.flashcardSession ?: return@update state
            val currentWord = session.currentCard?.word
            val promoted = if (promoteToLearned && currentWord != null) {
                session.promotedToLearned + currentWord
            } else {
                session.promotedToLearned
            }
            val nextIdx = session.currentIndex + 1
            val completed = nextIdx >= session.cards.size
            state.copy(
                flashcardSession = session.copy(
                    currentIndex = nextIdx,
                    isFlipped = false,
                    promotedToLearned = promoted,
                    reviewedCount = session.reviewedCount + 1,
                    isCompleted = completed,
                    translationState = TranslationUiState.Idle
                )
            )
        }
    }

    fun translateCurrentFlashcard() {
        val session = _uiState.value.flashcardSession ?: return
        val entry = session.currentCard ?: return
        val targetLang = _uiState.value.preferences.nativeLanguage

        when (val current = session.translationState) {
            is TranslationUiState.Success -> {
                _uiState.update { state ->
                    state.copy(
                        flashcardSession = state.flashcardSession?.copy(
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
                            flashcardSession = state.flashcardSession?.copy(
                                translationState = TranslationUiState.Loading
                            )
                        )
                    }
                    when (val result = translationRepository.translateWord(entry, targetLang)) {
                        is TranslationResult.Success -> {
                            _uiState.update { state ->
                                if (state.flashcardSession?.currentCard?.word == entry.word) {
                                    state.copy(
                                        flashcardSession = state.flashcardSession.copy(
                                            translationState = TranslationUiState.Success(result.data, isVisible = true)
                                        )
                                    )
                                } else state
                            }
                        }
                        is TranslationResult.Error -> {
                            _uiState.update { state ->
                                if (state.flashcardSession?.currentCard?.word == entry.word) {
                                    state.copy(
                                        flashcardSession = state.flashcardSession.copy(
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

    fun closeFlashcards() {
        translationJob?.cancel()
        _uiState.update { it.copy(flashcardSession = null) }
    }

    // ==================== MULTIPLE-CHOICE QUIZ MODE ====================

    fun startQuiz() {
        val learningEntries = _uiState.value.learningItems.map { it.entry }.shuffled()
        if (learningEntries.isEmpty()) return

        val allPool = LexiconCatalog.allEntries()
        val questions = learningEntries.take(10).mapIndexed { index, target ->
            val promptIsDefinition = index % 2 == 0
            val distractors = allPool
                .filter { it.word != target.word }
                .shuffled()
                .take(3)

            if (promptIsDefinition) {
                val rawOptions = (distractors.map { it.word } + target.word).shuffled()
                QuizQuestion(
                    targetEntry = target,
                    promptIsDefinition = true,
                    promptText = target.definition,
                    options = rawOptions,
                    correctOptionIndex = rawOptions.indexOf(target.word)
                )
            } else {
                val rawOptions = (distractors.map { it.definition } + target.definition).shuffled()
                QuizQuestion(
                    targetEntry = target,
                    promptIsDefinition = false,
                    promptText = target.word,
                    options = rawOptions,
                    correctOptionIndex = rawOptions.indexOf(target.definition)
                )
            }
        }

        _uiState.update { it.copy(quizSession = QuizSession(questions = questions)) }
    }

    fun answerQuizOption(optionIndex: Int) {
        val session = _uiState.value.quizSession ?: return
        val question = session.currentQuestion ?: return
        if (session.selectedOptionIndex != null) return

        val isCorrect = optionIndex == question.correctOptionIndex
        val soundEnabled = _uiState.value.preferences.soundEnabled
        if (isCorrect) {
            audioManager.playWordFound(soundEnabled)
        } else {
            audioManager.playInvalidWord(soundEnabled)
        }

        _uiState.update { state ->
            val s = state.quizSession ?: return@update state
            state.copy(
                quizSession = s.copy(
                    selectedOptionIndex = optionIndex,
                    score = if (isCorrect) s.score + 1 else s.score,
                    correctWords = if (isCorrect) s.correctWords + question.targetEntry.word else s.correctWords
                )
            )
        }
    }

    fun nextQuizQuestion() {
        _uiState.update { state ->
            val s = state.quizSession ?: return@update state
            val nextIdx = s.currentIndex + 1
            val finished = nextIdx >= s.questions.size
            if (finished) {
                audioManager.playLevelComplete(state.preferences.soundEnabled)
            }
            state.copy(
                quizSession = s.copy(
                    currentIndex = nextIdx,
                    selectedOptionIndex = null,
                    isFinished = finished
                )
            )
        }
    }

    fun promoteCorrectQuizWordsToLearned() {
        val session = _uiState.value.quizSession ?: return
        val toPromote = session.correctWords
        if (toPromote.isEmpty()) return
        viewModelScope.launch {
            toPromote.forEach { word ->
                repository.updateVocabularyStatus(word, VocabularyStatus.LEARNED)
            }
        }
        _uiState.update { state ->
            state.copy(
                quizSession = state.quizSession?.copy(promotedAllCorrect = true)
            )
        }
    }

    fun closeQuiz() {
        _uiState.update { it.copy(quizSession = null) }
    }

    class Factory(
        private val repository: WordCraftRepository,
        private val translationRepository: TranslationRepository,
        private val audioManager: AudioFeedbackManager
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return VocabularyViewModel(repository, translationRepository, audioManager) as T
        }
    }
}
