package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WordCraftDao {

    @Query("SELECT * FROM level_progress ORDER BY levelNumber ASC")
    fun observeAllLevelProgress(): Flow<List<LevelProgressEntity>>

    @Query("SELECT * FROM level_progress WHERE levelNumber = :levelNumber")
    fun observeLevelProgress(levelNumber: Int): Flow<LevelProgressEntity?>

    @Query("SELECT * FROM level_progress WHERE levelNumber = :levelNumber")
    suspend fun getLevelProgressOnce(levelNumber: Int): LevelProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLevelProgress(progress: LevelProgressEntity)

    @Query("SELECT * FROM user_vocabulary ORDER BY savedAt DESC")
    fun observeAllVocabulary(): Flow<List<UserVocabularyEntity>>

    @Query("SELECT * FROM user_vocabulary WHERE status = :status ORDER BY savedAt DESC")
    fun observeVocabularyByStatus(status: String): Flow<List<UserVocabularyEntity>>

    @Query("SELECT * FROM user_vocabulary WHERE word = :word")
    suspend fun getVocabularyOnce(word: String): UserVocabularyEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertVocabulary(entry: UserVocabularyEntity)

    @Query("UPDATE user_vocabulary SET status = :status, reviewCount = reviewCount + 1, lastReviewedAt = :timestamp WHERE word = :word")
    suspend fun updateVocabularyStatus(word: String, status: String, timestamp: Long = System.currentTimeMillis())

    @Query("DELETE FROM user_vocabulary WHERE word = :word")
    suspend fun deleteVocabulary(word: String)

    @Query("SELECT * FROM translation_cache WHERE word = :word AND languageCode = :languageCode")
    suspend fun getCachedTranslation(word: String, languageCode: String): TranslationCacheEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTranslation(cache: TranslationCacheEntity)
}
