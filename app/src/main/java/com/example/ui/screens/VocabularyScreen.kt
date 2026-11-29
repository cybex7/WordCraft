package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.VocabularyStatus
import com.example.ui.components.VocabularyCardSheet
import com.example.ui.theme.LearnedSage
import com.example.ui.theme.LearnedSageContainer
import com.example.ui.theme.LearningAmber
import com.example.ui.theme.LearningAmberContainer
import com.example.viewmodel.VocabListItem
import com.example.viewmodel.VocabularyUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VocabularyScreen(
    uiState: VocabularyUiState,
    showBackButton: Boolean,
    onNavigateBack: () -> Unit,
    onSelectTab: (Int) -> Unit,
    onSearchChange: (String) -> Unit,
    onPronounce: (String) -> Unit,
    onInspectWord: (VocabListItem) -> Unit,
    onDismissInspect: () -> Unit,
    onToggleDetailTranslate: () -> Unit,
    onMoveWordStatus: (String, VocabularyStatus) -> Unit,
    onStartFlashcards: () -> Unit,
    onStartQuiz: () -> Unit,
    onFlipFlashcard: () -> Unit,
    onFlashcardKeepLearning: () -> Unit,
    onFlashcardMarkLearned: () -> Unit,
    onTranslateFlashcard: () -> Unit,
    onCloseFlashcards: () -> Unit,
    onAnswerQuiz: (Int) -> Unit,
    onNextQuizQuestion: () -> Unit,
    onPromoteQuizCorrectWords: () -> Unit,
    onCloseQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Full-screen Review Overlays if active
    val flashcardSession = uiState.flashcardSession
    if (flashcardSession != null) {
        FlashcardReviewScreen(
            session = flashcardSession,
            nativeLanguage = uiState.preferences.nativeLanguage,
            onPronounce = onPronounce,
            onFlip = onFlipFlashcard,
            onKeepLearning = onFlashcardKeepLearning,
            onMarkLearned = onFlashcardMarkLearned,
            onToggleTranslate = onTranslateFlashcard,
            onClose = onCloseFlashcards
        )
        return
    }

    val quizSession = uiState.quizSession
    if (quizSession != null) {
        QuizReviewScreen(
            session = quizSession,
            onPronounce = onPronounce,
            onSelectOption = onAnswerQuiz,
            onNext = onNextQuizQuestion,
            onPromoteCorrectWords = onPromoteQuizCorrectWords,
            onClose = onCloseQuiz
        )
        return
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (showBackButton) {
                    IconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier.testTag("vocab_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                }
                Column {
                    Text(
                        text = "My Vocabulary",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${uiState.learningItems.size} learning · ${uiState.learnedItems.size} learned",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Two Category Tabs: Currently Learning / Learned Words
            PrimaryTabRow(
                selectedTabIndex = uiState.selectedTabIndex,
                containerColor = MaterialTheme.colorScheme.background
            ) {
                Tab(
                    selected = uiState.selectedTabIndex == 0,
                    onClick = { onSelectTab(0) },
                    modifier = Modifier.testTag("vocab_tab_learning"),
                    text = {
                        Text(
                            text = "Currently Learning (${uiState.learningItems.size})",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                )
                Tab(
                    selected = uiState.selectedTabIndex == 1,
                    onClick = { onSelectTab(1) },
                    modifier = Modifier.testTag("vocab_tab_learned"),
                    text = {
                        Text(
                            text = "Learned Words (${uiState.learnedItems.size})",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                )
            }

            // Search bar
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = onSearchChange,
                placeholder = { Text("Search saved words or CEFR level…") },
                leadingIcon = {
                    Icon(imageVector = Icons.Rounded.Search, contentDescription = "Search vocabulary")
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
                    .testTag("vocab_search_field")
            )

            val activeItems = if (uiState.selectedTabIndex == 0) {
                uiState.filteredLearning
            } else {
                uiState.filteredLearned
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Review Mode Launchers inside Currently Learning tab
                if (uiState.selectedTabIndex == 0 && uiState.learningItems.isNotEmpty()) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            ReviewModeCard(
                                title = "Flip Flashcards",
                                subtitle = "${uiState.learningItems.size} cards ready",
                                icon = Icons.Rounded.Style,
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                testTag = "vocab_start_flashcards_button",
                                onClick = onStartFlashcards,
                                modifier = Modifier.weight(1f)
                            )
                            ReviewModeCard(
                                title = "Quick Quiz",
                                subtitle = "4-choice practice",
                                icon = Icons.Rounded.Quiz,
                                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                testTag = "vocab_start_quiz_button",
                                onClick = onStartQuiz,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                if (activeItems.isEmpty()) {
                    item {
                        EmptyVocabularyState(
                            isLearningTab = uiState.selectedTabIndex == 0,
                            hasSearchQuery = uiState.searchQuery.isNotBlank()
                        )
                    }
                } else {
                    items(activeItems, key = { it.entity.word }) { item ->
                        VocabularyWordRowCard(
                            item = item,
                            isLearningTab = uiState.selectedTabIndex == 0,
                            onPronounce = { onPronounce(item.entry.word) },
                            onInspect = { onInspectWord(item) },
                            onToggleStatus = {
                                val nextStatus = if (uiState.selectedTabIndex == 0) {
                                    VocabularyStatus.LEARNED
                                } else {
                                    VocabularyStatus.LEARNING
                                }
                                onMoveWordStatus(item.entity.word, nextStatus)
                            }
                        )
                    }
                }

                item { Spacer(modifier = Modifier.height(12.dp)) }
            }
        }
    }

    // Word Detail Bottom Sheet (with TTS & on-demand Translation)
    val inspected = uiState.inspectedCard
    if (inspected != null) {
        VocabularyCardSheet(
            card = inspected,
            nativeLanguage = uiState.preferences.nativeLanguage,
            onPronounce = { onPronounce(inspected.entry.word) },
            onToggleTranslate = onToggleDetailTranslate,
            onMarkKnown = {
                onMoveWordStatus(inspected.entry.word, VocabularyStatus.LEARNED)
                onDismissInspect()
            },
            onSaveToLearn = {
                onMoveWordStatus(inspected.entry.word, VocabularyStatus.LEARNING)
                onDismissInspect()
            },
            onDismiss = onDismissInspect
        )
    }
}

@Composable
private fun ReviewModeCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    containerColor: androidx.compose.ui.graphics.Color,
    contentColor: androidx.compose.ui.graphics.Color,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(20.dp),
        color = containerColor
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(26.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = contentColor
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = contentColor.copy(alpha = 0.78f)
            )
        }
    }
}

@Composable
private fun VocabularyWordRowCard(
    item: VocabListItem,
    isLearningTab: Boolean,
    onPronounce: () -> Unit,
    onInspect: () -> Unit,
    onToggleStatus: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onInspect)
            .testTag("vocab_item_${item.entity.word.lowercase()}"),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = item.entry.word.lowercase().replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Surface(
                        color = if (isLearningTab) LearningAmberContainer else LearnedSageContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = item.entry.cefrLevel,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isLearningTab) LearningAmber else LearnedSage,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.entry.definition,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(
                onClick = onPronounce,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                    contentDescription = "Pronounce ${item.entry.word}",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            FilledTonalIconButton(
                onClick = onToggleStatus,
                modifier = Modifier.size(48.dp),
                shape = CircleShape,
                colors = IconButtonDefaults.filledTonalIconButtonColors(
                    containerColor = if (isLearningTab) LearnedSageContainer else MaterialTheme.colorScheme.surfaceContainerHigh,
                    contentColor = if (isLearningTab) LearnedSage else MaterialTheme.colorScheme.onSurfaceVariant
                )
            ) {
                Icon(
                    imageVector = if (isLearningTab) Icons.Rounded.CheckCircle else Icons.Rounded.Replay,
                    contentDescription = if (isLearningTab) "Mark as Learned" else "Move back to Learning"
                )
            }
        }
    }
}

@Composable
private fun EmptyVocabularyState(
    isLearningTab: Boolean,
    hasSearchQuery: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 48.dp, horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            shape = CircleShape,
            modifier = Modifier.size(68.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = if (isLearningTab) Icons.Rounded.BookmarkBorder else Icons.Rounded.MenuBook,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = when {
                hasSearchQuery -> "No matching words found"
                isLearningTab -> "Your Learning Deck is Empty"
                else -> "No Mastered Words Yet"
            },
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = when {
                hasSearchQuery -> "Try searching by another English word or CEFR tag."
                isLearningTab -> "Solve puzzle words and tap \"Save to Learn\" to practice them with Flip Flashcards and Quick Quizzes."
                else -> "Tap \"I Know It\" on discovered words or graduate cards from Flip Flashcards to build your mastered list."
            },
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}
