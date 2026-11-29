package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "level_progress")
data class LevelProgressEntity(
    @PrimaryKey val levelNumber: Int,
    val foundWordsCsv: String = "",
    val bonusWordsCsv: String = "",
    val revealedCellsCsv: String = "",
    val isCompleted: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
) {
    fun foundWordsSet(): Set<String> = parseCsv(foundWordsCsv)
    fun bonusWordsSet(): Set<String> = parseCsv(bonusWordsCsv)
    fun revealedCellsSet(): Set<String> = parseCsv(revealedCellsCsv)

    companion object {
        fun parseCsv(csv: String): Set<String> =
            if (csv.isBlank()) emptySet() else csv.split(",").filter { it.isNotBlank() }.toSet()

        fun toCsv(items: Set<String>): String = items.sorted().joinToString(",")
    }
}

@Entity(tableName = "user_vocabulary")
data class UserVocabularyEntity(
    @PrimaryKey val word: String,
    val status: String, // "LEARNING" or "LEARNED"
    val levelNumber: Int,
    val reviewCount: Int = 0,
    val lastReviewedAt: Long = 0L,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "translation_cache",
    primaryKeys = ["word", "languageCode"]
)
data class TranslationCacheEntity(
    val word: String,
    val languageCode: String,
    val translatedWord: String,
    val translatedDefinition: String,
    val translatedSynonymsPipe: String,
    val translatedAntonymsPipe: String,
    val cachedAt: Long = System.currentTimeMillis()
)
