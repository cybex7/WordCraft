package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.LevelCatalog
import com.example.data.model.PuzzleLevel
import com.example.data.model.SeasonChapter
import com.example.ui.theme.SeasonPalettes
import com.example.ui.theme.SparkGold
import com.example.viewmodel.AppUiState

@Composable
fun JourneyHomeScreen(
    uiState: AppUiState,
    onPlayLevel: (Int) -> Unit,
    onOpenVocabulary: () -> Unit,
    modifier: Modifier = Modifier
) {
    val recommendedLevel = LevelCatalog.levelByNumber(uiState.nextRecommendedLevel)
    val darkTheme = isSystemInDarkTheme()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Editorial Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "WordCraft",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Four Seasons of Iran · English Journey",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Sparks Counter Pill
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            shape = RoundedCornerShape(50)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = "Sparks balance",
                                    tint = SparkGold,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(5.dp))
                                Text(
                                    text = "${uiState.preferences.sparksBalance}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        // Quick My Vocabulary pill
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .clickable(onClick = onOpenVocabulary)
                                .testTag("home_vocab_shortcut"),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.MenuBook,
                                    contentDescription = "My Vocabulary",
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(5.dp))
                                Text(
                                    text = "${uiState.learningCount + uiState.learnedCount}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }
                }
            }

            // Continue Playing Hero Banner
            item {
                val chapter = LevelCatalog.chapterFor(recommendedLevel.seasonId)
                val palette = SeasonPalettes.forSeason(chapter.id, darkTheme)
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = palette.primaryContainer,
                    border = BorderStroke(1.dp, palette.primary.copy(alpha = 0.28f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "NEXT EXPEDITION · ${recommendedLevel.cefrLevel}",
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.primary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Level ${recommendedLevel.levelNumber}: ${recommendedLevel.title}",
                                style = MaterialTheme.typography.titleLarge,
                                color = palette.onPrimaryContainer
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "${chapter.title} · ${uiState.completedLevelsCount}/${LevelCatalog.levels.size} completed",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.onPrimaryContainer.copy(alpha = 0.78f)
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Button(
                            onClick = { onPlayLevel(recommendedLevel.levelNumber) },
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = palette.primary,
                                contentColor = palette.onPrimary
                            ),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("home_continue_play_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Play")
                        }
                    }
                }
            }

            // Section Title
            item {
                Text(
                    text = "Seasonal Chapters",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            // Four Seasons of Iran Chapter Cards
            items(LevelCatalog.chapters, key = { it.id.name }) { chapter ->
                val seasonLevels = LevelCatalog.levelsForSeason(chapter.id)
                val completedInSeason = uiState.completedCountForSeason(chapter.id)
                SeasonChapterCard(
                    chapter = chapter,
                    levels = seasonLevels,
                    completedCount = completedInSeason,
                    uiState = uiState,
                    onPlayLevel = onPlayLevel
                )
            }

            item { Spacer(modifier = Modifier.height(8.dp)) }
        }
    }
}

@Composable
private fun SeasonChapterCard(
    chapter: SeasonChapter,
    levels: List<PuzzleLevel>,
    completedCount: Int,
    uiState: AppUiState,
    onPlayLevel: (Int) -> Unit
) {
    val darkTheme = isSystemInDarkTheme()
    val palette = SeasonPalettes.forSeason(chapter.id, darkTheme)

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("season_card_${chapter.id.name.lowercase()}")
    ) {
        Column {
            // Atmospheric watercolor travel header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(148.dp)
            ) {
                Image(
                    painter = painterResource(id = chapter.backgroundRes),
                    contentDescription = "${chapter.title} — ${chapter.location}",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Black.copy(alpha = 0.14f),
                                    Color.Black.copy(alpha = 0.68f)
                                )
                            )
                        )
                )

                // CEFR Band Chip top-right
                Surface(
                    color = palette.primary.copy(alpha = 0.92f),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(14.dp)
                ) {
                    Text(
                        text = chapter.cefrBand,
                        style = MaterialTheme.typography.labelSmall,
                        color = palette.onPrimary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }

                // Title & Location bottom-left
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                ) {
                    Text(
                        text = chapter.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White
                    )
                    Text(
                        text = chapter.location,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.88f)
                    )
                }
            }

            // Description, progress bar, and level buttons
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = chapter.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    LinearProgressIndicator(
                        progress = { completedCount.toFloat() / levels.size.coerceAtLeast(1) },
                        color = palette.primary,
                        trackColor = palette.primaryContainer,
                        modifier = Modifier
                            .weight(1f)
                            .height(7.dp)
                            .clip(RoundedCornerShape(50))
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "$completedCount / ${levels.size}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // 4 Level Selector Chips
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    levels.forEach { level ->
                        val isCompleted = uiState.progressByLevel[level.levelNumber]?.isCompleted == true
                        val isUnlocked = uiState.isLevelUnlocked(level.levelNumber)

                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .height(54.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .clickable(enabled = isUnlocked) { onPlayLevel(level.levelNumber) }
                                .testTag("level_button_${level.levelNumber}"),
                            shape = RoundedCornerShape(14.dp),
                            color = when {
                                isCompleted -> palette.primary
                                isUnlocked -> palette.primaryContainer
                                else -> MaterialTheme.colorScheme.surfaceContainerHigh
                            },
                            border = if (isUnlocked && !isCompleted) {
                                BorderStroke(1.dp, palette.primary.copy(alpha = 0.45f))
                            } else null
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    when {
                                        isCompleted -> Icon(
                                            imageVector = Icons.Rounded.Check,
                                            contentDescription = "Level completed",
                                            tint = palette.onPrimary,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        !isUnlocked -> Icon(
                                            imageVector = Icons.Rounded.Lock,
                                            contentDescription = "Level locked",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                                            modifier = Modifier.size(13.dp)
                                        )
                                    }
                                    if (isCompleted || !isUnlocked) {
                                        Spacer(modifier = Modifier.width(3.dp))
                                    }
                                    Text(
                                        text = "Lv ${level.levelNumber}",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = when {
                                            isCompleted -> palette.onPrimary
                                            isUnlocked -> palette.onPrimaryContainer
                                            else -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                                        }
                                    )
                                }
                                Text(
                                    text = level.cefrLevel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = when {
                                        isCompleted -> palette.onPrimary.copy(alpha = 0.85f)
                                        isUnlocked -> palette.primary
                                        else -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
