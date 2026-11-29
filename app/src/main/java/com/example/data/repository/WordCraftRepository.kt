package com.example.data.repository

import com.example.data.local.LevelProgressEntity
import com.example.data.local.UserPreferences
import com.example.data.local.UserPreferencesStore
import com.example.data.local.UserVocabularyEntity
import com.example.data.local.WordCraftDao
import com.example.data.model.VocabularyStatus
import kotlinx.coroutines.flow.Flow

class WordCraftRepository(
    private val dao: WordCraftDao,
    private val prefsStore: UserPreferencesStore
) {
    val preferencesFlow: Flow<UserPreferences> = prefsStore.preferencesFlow

    val allLevelProgressFlow: Flow<List<LevelProgressEntity>> = dao.observeAllLevelProgress()

    val allVocabularyFlow: Flow<List<UserVocabularyEntity>> = dao.observeAllVocabulary()

    val learningVocabularyFlow: Flow<List<UserVocabularyEntity>> =
        dao.observeVocabularyByStatus(VocabularyStatus.LEARNING.name)

    val learnedVocabularyFlow: Flow<List<UserVocabularyEntity>> =
        dao.observeVocabularyByStatus(VocabularyStatus.LEARNED.name)

    fun observeLevelProgress(levelNumber: Int): Flow<LevelProgressEntity?> =
        dao.observeLevelProgress(levelNumber)

    suspend fun getLevelProgressOnce(levelNumber: Int): LevelProgressEntity? =
        dao.getLevelProgressOnce(levelNumber)

    suspend fun saveLevelProgress(progress: LevelProgressEntity) {
        dao.upsertLevelProgress(progress)
    }

    suspend fun saveVocabularyWord(word: String, status: VocabularyStatus, levelNumber: Int) {
        val normalized = word.uppercase()
        val existing = dao.getVocabularyOnce(normalized)
        dao.upsertVocabulary(
            UserVocabularyEntity(
                word = normalized,
                status = status.name,
                levelNumber = existing?.levelNumber ?: levelNumber,
                reviewCount = (existing?.reviewCount ?: 0) + if (existing != null) 1 else 0,
                lastReviewedAt = System.currentTimeMillis(),
                savedAt = existing?.savedAt ?: System.currentTimeMillis()
            )
        )
    }

    suspend fun updateVocabularyStatus(word: String, status: VocabularyStatus) {
        dao.updateVocabularyStatus(word.uppercase(), status.name)
    }

    suspend fun deleteVocabularyWord(word: String) {
        dao.deleteVocabulary(word.uppercase())
    }

    suspend fun completeOnboarding(languageCode: String) =
        prefsStore.completeOnboarding(languageCode)

    suspend fun setNativeLanguage(languageCode: String) =
        prefsStore.setNativeLanguage(languageCode)

    suspend fun setSoundEnabled(enabled: Boolean) =
        prefsStore.setSoundEnabled(enabled)

    suspend fun setHapticsEnabled(enabled: Boolean) =
        prefsStore.setHapticsEnabled(enabled)

    suspend fun adjustSparks(delta: Int) =
        prefsStore.adjustSparks(delta)

    suspend fun setLastPlayedLevel(levelNumber: Int) =
        prefsStore.setLastPlayedLevel(levelNumber)
}
