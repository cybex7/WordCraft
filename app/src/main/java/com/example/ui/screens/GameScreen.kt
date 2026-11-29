package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.model.GridCellCoord
import com.example.data.model.LevelCatalog
import com.example.ui.components.CrosswordGridView
import com.example.ui.components.LetterWheelView
import com.example.ui.components.VocabularyCardSheet
import com.example.ui.theme.ErrorTerracotta
import com.example.ui.theme.ErrorTerracottaContainer
import com.example.ui.theme.LearnedSage
import com.example.ui.theme.LearnedSageContainer
import com.example.ui.theme.LocalSeasonPalette
import com.example.ui.theme.SparkGold
import com.example.viewmodel.FeedbackTone
import com.example.viewmodel.GameUiState
import kotlin.math.roundToInt

@Composable
fun GameScreen(
    uiState: GameUiState,
    onNavigateBack: () -> Unit,
    onOpenVocabulary: () -> Unit,
    onLetterPicked: (Int) -> Unit,
    onSubmitWord: (String) -> Unit,
    onCellTap: (GridCellCoord) -> Unit,
    onShuffle: () -> Unit,
    onUseHint: () -> Unit,
    onPronounce: (String) -> Unit,
    onToggleTranslate: () -> Unit,
    onMarkKnown: () -> Unit,
    onSaveToLearn: () -> Unit,
    onDismissVocabCard: () -> Unit,
    onNextLevel: (Int) -> Unit,
    onDismissLevelComplete: () -> Unit
) {
    val chapter = remember(uiState.level.seasonId) {
        LevelCatalog.chapterFor(uiState.level.seasonId)
    }
    val seasonPalette = LocalSeasonPalette.current
    var activeSwipeWord by remember(uiState.level.levelNumber) { mutableStateOf("") }

    // Shake animation for invalid words
    val shakeOffset = remember { Animatable(0f) }
    LaunchedEffect(uiState.invalidShakeTrigger) {
        if (uiState.invalidShakeTrigger > 0) {
            listOf(-14f, 14f, -10f, 10f, -5f, 0f).forEach { target ->
                shakeOffset.animateTo(target, animationSpec = tween(42))
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Atmospheric Four Seasons of Iran watercolor backdrop
        Image(
            painter = painterResource(id = chapter.backgroundRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
            alpha = 0.30f
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            seasonPalette.gradientTop.copy(alpha = 0.78f),
                            seasonPalette.gradientBottom.copy(alpha = 0.65f),
                            seasonPalette.gradientBottom.copy(alpha = 0.90f)
                        )
                    )
                )
        )

        // Centered Responsive Game Column
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxSize()
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Top Bar: Back, Season & Level Info, Sparks, My Vocabulary Shortcut
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    FilledTonalIconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("game_back_button"),
                        colors = IconButtonDefaults.filledTonalIconButtonColors(
                            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)
                        )
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back to chapters"
                        )
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.weight(1f).padding(horizontal = 8.dp)
                    ) {
                        Text(
                            text = "Level ${uiState.level.levelNumber} · ${uiState.level.cefrLevel}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "${chapter.title} — ${uiState.level.title}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = "Sparks",
                                    tint = SparkGold,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${uiState.preferences.sparksBalance}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        BadgedBox(
                            badge = {
                                if (uiState.learningWordsCount > 0) {
                                    Badge {
                                        Text("${uiState.learningWordsCount}")
                                    }
                                }
                            }
                        ) {
                            FilledTonalIconButton(
                                onClick = onOpenVocabulary,
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("game_vocab_button"),
                                colors = IconButtonDefaults.filledTonalIconButtonColors(
                                    containerColor = MaterialTheme.colorScheme.primaryContainer
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.MenuBook,
                                    contentDescription = "Open My Vocabulary",
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                // Subtle Word Progress Counter
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "${uiState.foundWords.size} / ${uiState.level.placedWords.size} words",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (uiState.bonusWordsFound.isNotEmpty()) {
                        Text(
                            text = "· ${uiState.bonusWordsFound.size} bonus",
                            style = MaterialTheme.typography.labelMedium,
                            color = seasonPalette.primary
                        )
                    }
                    if (uiState.foundWords.isNotEmpty()) {
                        Text(
                            text = "· Tap solved words to review",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Crossword Grid Area (dynamically scales to available space)
                CrosswordGridView(
                    level = uiState.level,
                    foundWords = uiState.foundWords,
                    revealedCells = uiState.revealedCells,
                    recentlySolvedWord = uiState.recentlySolvedWord,
                    onCellTap = onCellTap,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(vertical = 4.dp)
                )

                // Live Word Preview Pill / Status Feedback Pill
                Box(
                    modifier = Modifier
                        .height(44.dp)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    when {
                        activeSwipeWord.isNotEmpty() -> {
                            Surface(
                                color = seasonPalette.primary,
                                shape = RoundedCornerShape(50),
                                shadowElevation = 4.dp,
                                modifier = Modifier.offset { IntOffset(shakeOffset.value.roundToInt(), 0) }
                            ) {
                                Text(
                                    text = activeSwipeWord,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        letterSpacing = 3.sp,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = seasonPalette.onPrimary,
                                    modifier = Modifier.padding(horizontal = 22.dp, vertical = 8.dp)
                                )
                            }
                        }
                        uiState.feedback != null -> {
                            val fb = uiState.feedback
                            val (bg, fg) = when (fb.tone) {
                                FeedbackTone.SUCCESS -> LearnedSageContainer to LearnedSage
                                FeedbackTone.BONUS -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
                                FeedbackTone.ERROR -> ErrorTerracottaContainer to ErrorTerracotta
                                FeedbackTone.INFO -> MaterialTheme.colorScheme.surface.copy(alpha = 0.92f) to MaterialTheme.colorScheme.onSurface
                            }
                            Surface(
                                color = bg,
                                shape = RoundedCornerShape(50),
                                shadowElevation = 2.dp,
                                modifier = Modifier.offset { IntOffset(shakeOffset.value.roundToInt(), 0) }
                            ) {
                                Text(
                                    text = fb.message,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = fg,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                                )
                            }
                        }
                        else -> {
                            Text(
                                text = "Swipe letters to form words",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.78f)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                // Bottom Wheel & Side Controls (Shuffle + LetterWheel + Hint)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    // Shuffle Button
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        FilledTonalIconButton(
                            onClick = onShuffle,
                            modifier = Modifier
                                .size(54.dp)
                                .testTag("game_shuffle_button"),
                            shape = CircleShape,
                            colors = IconButtonDefaults.filledTonalIconButtonColors(
                                containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                                contentColor = MaterialTheme.colorScheme.onSurface
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Shuffle,
                                contentDescription = "Shuffle letters",
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Shuffle",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    // Circular Letter Wheel
                    LetterWheelView(
                        letters = uiState.wheelLetters,
                        hapticsEnabled = uiState.preferences.hapticsEnabled,
                        onSelectionChanged = { activeSwipeWord = it },
                        onLetterPicked = onLetterPicked,
                        onWordSubmitted = onSubmitWord,
                        modifier = Modifier.size(228.dp)
                    )

                    // Hint Button
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        FilledTonalIconButton(
                            onClick = onUseHint,
                            modifier = Modifier
                                .size(54.dp)
                                .testTag("game_hint_button"),
                            shape = CircleShape,
                            colors = IconButtonDefaults.filledTonalIconButtonColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lightbulb,
                                contentDescription = "Reveal a letter hint",
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Hint · ${GameUiState.HINT_COST}✦",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Automatic Slide-Up Vocabulary Learning Card
        val activeCard = uiState.activeVocabCard
        if (activeCard != null) {
            VocabularyCardSheet(
                card = activeCard,
                nativeLanguage = uiState.preferences.nativeLanguage,
                onPronounce = { onPronounce(activeCard.entry.word) },
                onToggleTranslate = onToggleTranslate,
                onMarkKnown = onMarkKnown,
                onSaveToLearn = onSaveToLearn,
                onDismiss = onDismissVocabCard
            )
        }

        // Level Complete Celebration Dialog
        if (uiState.showLevelComplete) {
            LevelCompleteDialog(
                uiState = uiState,
                onNextLevel = {
                    onDismissLevelComplete()
                    if (uiState.hasNextLevel) {
                        onNextLevel(uiState.level.levelNumber + 1)
                    } else {
                        onNavigateBack()
                    }
                },
                onOpenVocabulary = {
                    onDismissLevelComplete()
                    onOpenVocabulary()
                },
                onDismiss = onDismissLevelComplete
            )
        }
    }
}

@Composable
private fun LevelCompleteDialog(
    uiState: GameUiState,
    onNextLevel: () -> Unit,
    onOpenVocabulary: () -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = CircleShape,
                    modifier = Modifier.size(64.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.EmojiEvents,
                            contentDescription = "Level completed",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(34.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Level ${uiState.level.levelNumber} Complete!",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "You discovered all ${uiState.level.placedWords.size} English words in ${uiState.level.title} and earned +${GameUiState.LEVEL_REWARD} Sparks.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = onNextLevel,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("level_complete_next_button"),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        text = if (uiState.hasNextLevel) "Continue to Level ${uiState.level.levelNumber + 1}" else "Return to Four Seasons"
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedButton(
                    onClick = onOpenVocabulary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("level_complete_vocab_button"),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.MenuBook,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Review My Vocabulary")
                }
            }
        }
    }
}
