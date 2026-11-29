package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.GridCellCoord
import com.example.data.model.PuzzleLevel
import com.example.ui.theme.LocalSeasonPalette
import com.example.ui.theme.PlusJakartaSansFontFamily

@Composable
fun CrosswordGridView(
    level: PuzzleLevel,
    foundWords: Set<String>,
    revealedCells: Set<GridCellCoord>,
    recentlySolvedWord: String?,
    onCellTap: (GridCellCoord) -> Unit,
    modifier: Modifier = Modifier
) {
    val seasonPalette = LocalSeasonPalette.current
    val cellMap = remember(level) { level.cellMap() }

    val solvedCoords = remember(level, foundWords) {
        level.placedWords
            .filter { it.word in foundWords }
            .flatMap { it.cells().map { pair -> pair.first } }
            .toSet()
    }

    val recentCoords = remember(level, recentlySolvedWord) {
        if (recentlySolvedWord == null) emptySet()
        else level.placedWords
            .filter { it.word == recentlySolvedWord }
            .flatMap { it.cells().map { pair -> pair.first } }
            .toSet()
    }

    BoxWithConstraints(
        modifier = modifier.testTag("crossword_grid"),
        contentAlignment = Alignment.Center
    ) {
        val spacing = 5.dp
        val maxTileW = (maxWidth - spacing * (level.gridCols - 1)) / level.gridCols
        val maxTileH = (maxHeight - spacing * (level.gridRows - 1)) / level.gridRows
        val tileSize = minOf(maxTileW, maxTileH, 46.dp).coerceAtLeast(28.dp)
        val letterFontSize = (tileSize.value * 0.50f).sp
        val tileCorner = (tileSize.value * 0.24f).dp

        Column(
            verticalArrangement = Arrangement.spacedBy(spacing),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            for (r in 0 until level.gridRows) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(spacing),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    for (c in 0 until level.gridCols) {
                        val coord = GridCellCoord(r, c)
                        val letter = cellMap[coord]
                        if (letter == null) {
                            Box(modifier = Modifier.size(tileSize))
                        } else {
                            val isSolved = coord in solvedCoords
                            val isHintRevealed = !isSolved && coord in revealedCells
                            val isRecent = coord in recentCoords

                            val scale by animateFloatAsState(
                                targetValue = if (isRecent) 1.07f else 1f,
                                animationSpec = spring(
                                    dampingRatio = Spring.DampingRatioMediumBouncy,
                                    stiffness = Spring.StiffnessMedium
                                ),
                                label = "tileScale"
                            )

                            val bgColor by animateColorAsState(
                                targetValue = when {
                                    isSolved -> seasonPalette.tileSolvedBg
                                    isHintRevealed -> MaterialTheme.colorScheme.secondaryContainer
                                    else -> MaterialTheme.colorScheme.surface.copy(alpha = 0.88f)
                                },
                                label = "tileBg"
                            )

                            val textColor by animateColorAsState(
                                targetValue = when {
                                    isSolved -> seasonPalette.tileSolvedText
                                    isHintRevealed -> MaterialTheme.colorScheme.onSecondaryContainer
                                    else -> Color.Transparent
                                },
                                label = "tileText"
                            )

                            val border = if (isSolved) {
                                BorderStroke(1.dp, seasonPalette.tileSolvedBg)
                            } else {
                                BorderStroke(
                                    1.2.dp,
                                    MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)
                                )
                            }

                            Surface(
                                modifier = Modifier
                                    .size(tileSize)
                                    .scale(scale)
                                    .semantics {
                                        contentDescription = when {
                                            isSolved -> "Solved tile $letter, tap to inspect word"
                                            isHintRevealed -> "Hint tile $letter"
                                            else -> "Unsolved crossword tile"
                                        }
                                    }
                                    .then(
                                        if (isSolved) {
                                            Modifier.clickable { onCellTap(coord) }
                                        } else {
                                            Modifier
                                        }
                                    ),
                                shape = RoundedCornerShape(tileCorner),
                                color = bgColor,
                                border = border,
                                shadowElevation = if (isSolved) 3.dp else 1.dp
                            ) {
                                Box(
                                    modifier = Modifier.fillMaxSize(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (isSolved || isHintRevealed) {
                                        Text(
                                            text = letter.toString(),
                                            fontFamily = PlusJakartaSansFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = letterFontSize,
                                            color = textColor
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
