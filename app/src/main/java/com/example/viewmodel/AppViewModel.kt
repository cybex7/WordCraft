package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.LevelProgressEntity
import com.example.data.local.UserPreferences
import com.example.data.model.LevelCatalog
import com.example.data.model.SeasonId
import com.example.data.repository.WordCraftRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AppUiState(
    val isReady: Boolean = false,
    val preferences: UserPreferences = UserPreferences(),
    val progressByLevel: Map<Int, LevelProgressEntity> = emptyMap(),
    val learningCount: Int = 0,
    val learnedCount: Int = 0,
    val completedLevelsCount: Int = 0,
    val activeSeasonId: SeasonId = SeasonId.SPRING
) {
    fun completedCountForSeason(seasonId: SeasonId): Int {
        val seasonLevels = LevelCatalog.levelsForSeason(seasonId)
        return seasonLevels.count { progressByLevel[it.levelNumber]?.isCompleted == true }
    }

    fun isLevelUnlocked(levelNumber: Int): Boolean {
        if (levelNumber <= 1) return true
        // Allow unlocking the next level once previous is complete, plus always allow first level of any season to explore if desired?
        // Better: linear unlock + unlock first level of each season? No, true progressive unlock feels rewarding, and let's unlock level 1 of Spring plus any completed or next-after-completed level, AND allow jumping into any season's first level? Let's unlock sequentially OR let user play level 1 of every season so they can experience all Four Seasons right away!
        val level = LevelCatalog.levelByNumber(levelNumber)
        val firstOfSeason = LevelCatalog.levelsForSeason(level.seasonId).first().levelNumber
        if (levelNumber == firstOfSeason) return true
        return progressByLevel[levelNumber - 1]?.isCompleted == true ||
            progressByLevel[levelNumber]?.isCompleted == true
    }

    val nextRecommendedLevel: Int
        get() {
            val firstIncomplete = LevelCatalog.levels.firstOrNull {
                progressByLevel[it.levelNumber]?.isCompleted != true
            }
            return firstIncomplete?.levelNumber ?: LevelCatalog.levels.last().levelNumber
        }
}

class AppViewModel(
    private val repository: WordCraftRepository
) : ViewModel() {

    private val _selectedSeason = MutableStateFlow<SeasonId?>(null)

    val uiState: StateFlow<AppUiState> = combine(
        repository.preferencesFlow,
        repository.allLevelProgressFlow,
        repository.learningVocabularyFlow,
        repository.learnedVocabularyFlow,
        _selectedSeason
    ) { prefs, progressList, learningList, learnedList, chosenSeason ->
        val progressMap = progressList.associateBy { it.levelNumber }
        val completedCount = progressList.count { it.isCompleted }
        val currentLevel = LevelCatalog.levelByNumber(prefs.lastPlayedLevel)
        AppUiState(
            isReady = true,
            preferences = prefs,
            progressByLevel = progressMap,
            learningCount = learningList.size,
            learnedCount = learnedList.size,
            completedLevelsCount = completedCount,
            activeSeasonId = chosenSeason ?: currentLevel.seasonId
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AppUiState(isReady = false)
    )

    fun completeOnboarding(languageCode: String) {
        viewModelScope.launch {
            repository.completeOnboarding(languageCode)
        }
    }

    fun setNativeLanguage(languageCode: String) {
        viewModelScope.launch {
            repository.setNativeLanguage(languageCode)
        }
    }

    fun setSoundEnabled(enabled: Boolean) {
        viewModelScope.launch {
            repository.setSoundEnabled(enabled)
        }
    }

    fun setHapticsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            repository.setHapticsEnabled(enabled)
        }
    }

    fun setActiveSeason(seasonId: SeasonId) {
        _selectedSeason.value = seasonId
    }

    class Factory(private val repository: WordCraftRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return AppViewModel(repository) as T
        }
    }
}
