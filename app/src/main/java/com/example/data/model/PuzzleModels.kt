package com.example.data.model

import androidx.annotation.DrawableRes

enum class SeasonId(val order: Int) {
    SPRING(0),
    SUMMER(1),
    AUTUMN(2),
    WINTER(3)
}

data class SeasonChapter(
    val id: SeasonId,
    val title: String,
    val location: String,
    val cefrBand: String,
    val description: String,
    @DrawableRes val backgroundRes: Int
)

enum class WordDirection {
    HORIZONTAL,
    VERTICAL
}

data class GridCellCoord(
    val row: Int,
    val col: Int
) {
    fun toKey(): String = "$row:$col"

    companion object {
        fun fromKey(key: String): GridCellCoord? {
            val parts = key.split(":")
            if (parts.size != 2) return null
            val r = parts[0].toIntOrNull() ?: return null
            val c = parts[1].toIntOrNull() ?: return null
            return GridCellCoord(r, c)
        }
    }
}

data class PlacedWord(
    val word: String,
    val startRow: Int,
    val startCol: Int,
    val direction: WordDirection
) {
    fun cells(): List<Pair<GridCellCoord, Char>> {
        return word.mapIndexed { index, ch ->
            val r = if (direction == WordDirection.VERTICAL) startRow + index else startRow
            val c = if (direction == WordDirection.HORIZONTAL) startCol + index else startCol
            GridCellCoord(r, c) to ch
        }
    }
}

data class PuzzleLevel(
    val levelNumber: Int,
    val seasonId: SeasonId,
    val title: String,
    val cefrLevel: String,
    val wheelLetters: List<Char>,
    val gridRows: Int,
    val gridCols: Int,
    val placedWords: List<PlacedWord>,
    val bonusWords: Set<String>
) {
    fun cellMap(): Map<GridCellCoord, Char> {
        val map = mutableMapOf<GridCellCoord, Char>()
        placedWords.forEach { pw ->
            pw.cells().forEach { (coord, ch) ->
                map[coord] = ch
            }
        }
        return map
    }

    fun wordsAt(coord: GridCellCoord): List<PlacedWord> {
        return placedWords.filter { pw -> pw.cells().any { it.first == coord } }
    }
}

data class WordEntry(
    val word: String,
    val partOfSpeech: String,
    val cefrLevel: String,
    val phonetic: String,
    val definition: String,
    val synonyms: List<String>,
    val antonyms: List<String>
)

enum class VocabularyStatus {
    LEARNING,
    LEARNED
}

data class TranslatedWordData(
    val word: String,
    val languageCode: String,
    val languageName: String,
    val isRtl: Boolean,
    val translatedWord: String,
    val translatedDefinition: String,
    val translatedSynonyms: List<String>,
    val translatedAntonyms: List<String>
)
