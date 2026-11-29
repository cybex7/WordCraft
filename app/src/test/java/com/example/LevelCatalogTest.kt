package com.example

import com.example.data.model.GridCellCoord
import com.example.data.model.LevelCatalog
import com.example.data.model.LexiconCatalog
import com.example.data.model.WordDirection
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LevelCatalogTest {

    @Test
    fun allSixteenLevelsHaveValidCrosswordGeometryAndLexiconCoverage() {
        assertEquals(16, LevelCatalog.levels.size)

        for (level in LevelCatalog.levels) {
            val grid = mutableMapOf<GridCellCoord, Char>()
            val wheelCounts = level.wheelLetters.groupingBy { it }.eachCount()

            for (placed in level.placedWords) {
                // 1. Every grid word must be constructible from wheelLetters multiset
                val wordCounts = placed.word.groupingBy { it }.eachCount()
                for ((ch, count) in wordCounts) {
                    val available = wheelCounts[ch] ?: 0
                    assertTrue(
                        "Level ${level.levelNumber} word ${placed.word} needs $count '$ch' but wheel only has $available",
                        available >= count
                    )
                }

                // 2. Every grid word must have an explicit LexiconCatalog entry
                assertTrue(
                    "Level ${level.levelNumber} word ${placed.word} missing from LexiconCatalog",
                    LexiconCatalog.entries.containsKey(placed.word)
                )

                // 3. Every cell must be in bounds and match any intersecting word's character
                for ((coord, ch) in placed.cells()) {
                    assertTrue(
                        "Level ${level.levelNumber} word ${placed.word} out of row bounds: ${coord.row}",
                        coord.row in 0 until level.gridRows
                    )
                    assertTrue(
                        "Level ${level.levelNumber} word ${placed.word} out of col bounds: ${coord.col}",
                        coord.col in 0 until level.gridCols
                    )
                    val existing = grid[coord]
                    if (existing != null) {
                        assertEquals(
                            "Level ${level.levelNumber} intersection mismatch at $coord for ${placed.word}",
                            existing,
                            ch
                        )
                    }
                    grid[coord] = ch
                }

                // 4. Cells immediately before start and after end along word axis must be empty
                val before = if (placed.direction == WordDirection.HORIZONTAL) {
                    GridCellCoord(placed.startRow, placed.startCol - 1)
                } else {
                    GridCellCoord(placed.startRow - 1, placed.startCol)
                }
                val after = if (placed.direction == WordDirection.HORIZONTAL) {
                    GridCellCoord(placed.startRow, placed.startCol + placed.word.length)
                } else {
                    GridCellCoord(placed.startRow + placed.word.length, placed.startCol)
                }
                assertFalse(
                    "Level ${level.levelNumber} word ${placed.word} collides with cell before start at $before",
                    grid.containsKey(before)
                )
                assertFalse(
                    "Level ${level.levelNumber} word ${placed.word} collides with cell after end at $after",
                    grid.containsKey(after)
                )
            }

            // 5. Verify every contiguous horizontal/vertical run of length >= 2 is a declared placedWord
            val declaredHorizontal = level.placedWords
                .filter { it.direction == WordDirection.HORIZONTAL }
                .map { it.word to GridCellCoord(it.startRow, it.startCol) }
                .toSet()
            val declaredVertical = level.placedWords
                .filter { it.direction == WordDirection.VERTICAL }
                .map { it.word to GridCellCoord(it.startRow, it.startCol) }
                .toSet()

            for (r in 0 until level.gridRows) {
                var c = 0
                while (c < level.gridCols) {
                    if (grid.containsKey(GridCellCoord(r, c))) {
                        val startC = c
                        val sb = StringBuilder()
                        while (c < level.gridCols && grid.containsKey(GridCellCoord(r, c))) {
                            sb.append(grid[GridCellCoord(r, c)])
                            c++
                        }
                        if (sb.length >= 2) {
                            assertTrue(
                                "Level ${level.levelNumber} has unintended horizontal adjacency '$sb' at ($r,$startC)",
                                (sb.toString() to GridCellCoord(r, startC)) in declaredHorizontal
                            )
                        }
                    } else {
                        c++
                    }
                }
            }

            for (c in 0 until level.gridCols) {
                var r = 0
                while (r < level.gridRows) {
                    if (grid.containsKey(GridCellCoord(r, c))) {
                        val startR = r
                        val sb = StringBuilder()
                        while (r < level.gridRows && grid.containsKey(GridCellCoord(r, c))) {
                            sb.append(grid[GridCellCoord(r, c)])
                            r++
                        }
                        if (sb.length >= 2) {
                            assertTrue(
                                "Level ${level.levelNumber} has unintended vertical adjacency '$sb' at ($startR,$c)",
                                (sb.toString() to GridCellCoord(startR, c)) in declaredVertical
                            )
                        }
                    } else {
                        r++
                    }
                }
            }

            // 6. Verify every bonus word can be formed from wheelLetters
            for (bonus in level.bonusWords) {
                val bonusCounts = bonus.groupingBy { it }.eachCount()
                for ((ch, count) in bonusCounts) {
                    val available = wheelCounts[ch] ?: 0
                    assertTrue(
                        "Level ${level.levelNumber} bonus word $bonus needs $count '$ch' but wheel only has $available",
                        available >= count
                    )
                }
            }
        }
    }

    @Test
    fun allLexiconWordsHaveCompleteOfflineTranslations() {
        val offlineLangs = listOf("fa", "ar", "es").map {
            com.example.data.model.SupportedLanguages.byCode(it)
        }
        for (word in LexiconCatalog.entries.keys) {
            for (lang in offlineLangs) {
                val translated = com.example.data.model.OfflineTranslationCatalog.get(word, lang)
                assertTrue(
                    "Missing offline translation for '$word' in '${lang.code}'",
                    translated != null
                )
                assertTrue(
                    "Blank translatedWord for '$word' in '${lang.code}'",
                    !translated!!.translatedWord.isBlank()
                )
                assertTrue(
                    "Blank translatedDefinition for '$word' in '${lang.code}'",
                    !translated.translatedDefinition.isBlank()
                )
                assertTrue(
                    "Empty translatedSynonyms for '$word' in '${lang.code}'",
                    translated.translatedSynonyms.isNotEmpty()
                )
            }
        }
    }
}
