package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.core.AudioFeedbackManager
import com.example.core.configureAppCheck
import com.example.data.local.UserPreferencesStore
import com.example.data.local.WordCraftDatabase
import com.example.data.model.LevelCatalog
import com.example.data.repository.TranslationRepository
import com.example.data.repository.WordCraftRepository
import com.example.ui.screens.GameScreen
import com.example.ui.screens.JourneyHomeScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.VocabularyScreen
import com.example.ui.theme.WordCraftTheme
import com.example.viewmodel.AppViewModel
import com.example.viewmodel.GameViewModel
import com.example.viewmodel.VocabularyViewModel

private const val ROUTE_HOME = "home"
private const val ROUTE_VOCABULARY = "vocabulary"
private const val ROUTE_SETTINGS = "settings"
private const val ROUTE_GAME = "game/{levelNumber}"

class MainActivity : ComponentActivity() {

    private lateinit var audioManager: AudioFeedbackManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure Firebase App Check synchronously with launch intent BEFORE UI or ViewModels
        configureAppCheck(this, intent)

        enableEdgeToEdge()

        val database = WordCraftDatabase.getInstance(applicationContext)
        val prefsStore = UserPreferencesStore(applicationContext)
        val repository = WordCraftRepository(database.dao(), prefsStore)
        val translationRepository = TranslationRepository(database.dao())
        audioManager = AudioFeedbackManager(applicationContext)

        setContent {
            val appViewModel: AppViewModel = viewModel(
                factory = AppViewModel.Factory(repository)
            )
            val gameViewModel: GameViewModel = viewModel(
                factory = GameViewModel.Factory(repository, translationRepository, audioManager)
            )
            val vocabularyViewModel: VocabularyViewModel = viewModel(
                factory = VocabularyViewModel.Factory(repository, translationRepository, audioManager)
            )

            WordCraftApp(
                appViewModel = appViewModel,
                gameViewModel = gameViewModel,
                vocabularyViewModel = vocabularyViewModel
            )
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (::audioManager.isInitialized) {
            audioManager.shutdown()
        }
    }
}

@Composable
fun WordCraftApp(
    appViewModel: AppViewModel,
    gameViewModel: GameViewModel,
    vocabularyViewModel: VocabularyViewModel
) {
    val appState by appViewModel.uiState.collectAsStateWithLifecycle()
    val gameState by gameViewModel.uiState.collectAsStateWithLifecycle()
    val vocabState by vocabularyViewModel.uiState.collectAsStateWithLifecycle()

    WordCraftTheme(seasonId = appState.activeSeasonId) {
        if (!appState.isReady) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
            return@WordCraftTheme
        }

        if (!appState.preferences.onboardingCompleted) {
            OnboardingScreen(
                initialLanguageCode = appState.preferences.nativeLanguageCode,
                onContinue = { chosenCode ->
                    appViewModel.completeOnboarding(chosenCode)
                }
            )
            return@WordCraftTheme
        }

        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = backStackEntry?.destination?.route

        val isTopLevelRoute = currentRoute in setOf(ROUTE_HOME, ROUTE_VOCABULARY, ROUTE_SETTINGS)
        val isInReviewOverlay = vocabState.flashcardSession != null || vocabState.quizSession != null

        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                if (isTopLevelRoute && !isInReviewOverlay) {
                    NavigationBar(
                        windowInsets = WindowInsets.navigationBars,
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ) {
                        NavigationBarItem(
                            selected = currentRoute == ROUTE_HOME,
                            onClick = {
                                navController.navigate(ROUTE_HOME) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (currentRoute == ROUTE_HOME) Icons.Rounded.Explore else Icons.Outlined.Explore,
                                    contentDescription = "Journey"
                                )
                            },
                            label = { Text("Journey") },
                            modifier = Modifier.testTag("nav_journey")
                        )

                        NavigationBarItem(
                            selected = currentRoute == ROUTE_VOCABULARY,
                            onClick = {
                                navController.navigate(ROUTE_VOCABULARY) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                BadgedBox(
                                    badge = {
                                        if (appState.learningCount > 0) {
                                            Badge { Text("${appState.learningCount}") }
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = if (currentRoute == ROUTE_VOCABULARY) Icons.Rounded.MenuBook else Icons.Outlined.MenuBook,
                                        contentDescription = "My Vocabulary"
                                    )
                                }
                            },
                            label = { Text("My Vocabulary") },
                            modifier = Modifier.testTag("nav_vocabulary")
                        )

                        NavigationBarItem(
                            selected = currentRoute == ROUTE_SETTINGS,
                            onClick = {
                                navController.navigate(ROUTE_SETTINGS) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (currentRoute == ROUTE_SETTINGS) Icons.Rounded.Settings else Icons.Outlined.Settings,
                                    contentDescription = "Settings"
                                )
                            },
                            label = { Text("Settings") },
                            modifier = Modifier.testTag("nav_settings")
                        )
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = ROUTE_HOME,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                composable(ROUTE_HOME) {
                    JourneyHomeScreen(
                        uiState = appState,
                        onPlayLevel = { levelNumber ->
                            val season = LevelCatalog.levelByNumber(levelNumber).seasonId
                            appViewModel.setActiveSeason(season)
                            navController.navigate("game/$levelNumber")
                        },
                        onOpenVocabulary = {
                            navController.navigate(ROUTE_VOCABULARY) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }

                composable(
                    route = ROUTE_GAME,
                    arguments = listOf(navArgument("levelNumber") { type = NavType.IntType })
                ) { entry ->
                    val levelNumber = entry.arguments?.getInt("levelNumber") ?: 1
                    LaunchedEffect(levelNumber) {
                        val season = LevelCatalog.levelByNumber(levelNumber).seasonId
                        appViewModel.setActiveSeason(season)
                        gameViewModel.loadLevel(levelNumber)
                    }

                    GameScreen(
                        uiState = gameState,
                        onNavigateBack = { navController.popBackStack() },
                        onOpenVocabulary = { navController.navigate(ROUTE_VOCABULARY) },
                        onLetterPicked = gameViewModel::onLetterSelected,
                        onSubmitWord = gameViewModel::submitSwipedWord,
                        onCellTap = gameViewModel::onGridCellTapped,
                        onShuffle = gameViewModel::shuffleWheel,
                        onUseHint = gameViewModel::useHint,
                        onPronounce = gameViewModel::pronounceWord,
                        onToggleTranslate = gameViewModel::toggleTranslation,
                        onMarkKnown = gameViewModel::markActiveWordAsKnown,
                        onSaveToLearn = gameViewModel::saveActiveWordToLearn,
                        onDismissVocabCard = gameViewModel::dismissActiveVocabCard,
                        onNextLevel = { nextLevelNumber ->
                            navController.navigate("game/$nextLevelNumber") {
                                popUpTo(ROUTE_GAME) { inclusive = true }
                            }
                        },
                        onDismissLevelComplete = gameViewModel::dismissLevelComplete
                    )
                }

                composable(ROUTE_VOCABULARY) {
                    val cameFromGame = navController.previousBackStackEntry?.destination?.route == ROUTE_GAME
                    VocabularyScreen(
                        uiState = vocabState,
                        showBackButton = cameFromGame,
                        onNavigateBack = { navController.popBackStack() },
                        onSelectTab = vocabularyViewModel::selectTab,
                        onSearchChange = vocabularyViewModel::updateSearchQuery,
                        onPronounce = vocabularyViewModel::pronounceWord,
                        onInspectWord = vocabularyViewModel::openWordDetail,
                        onDismissInspect = vocabularyViewModel::dismissWordDetail,
                        onToggleDetailTranslate = vocabularyViewModel::toggleDetailTranslation,
                        onMoveWordStatus = vocabularyViewModel::moveWordStatus,
                        onStartFlashcards = vocabularyViewModel::startFlashcards,
                        onStartQuiz = vocabularyViewModel::startQuiz,
                        onFlipFlashcard = vocabularyViewModel::flipFlashcard,
                        onFlashcardKeepLearning = vocabularyViewModel::flashcardKeepLearning,
                        onFlashcardMarkLearned = vocabularyViewModel::flashcardMarkLearned,
                        onTranslateFlashcard = vocabularyViewModel::translateCurrentFlashcard,
                        onCloseFlashcards = vocabularyViewModel::closeFlashcards,
                        onAnswerQuiz = vocabularyViewModel::answerQuizOption,
                        onNextQuizQuestion = vocabularyViewModel::nextQuizQuestion,
                        onPromoteQuizCorrectWords = vocabularyViewModel::promoteCorrectQuizWordsToLearned,
                        onCloseQuiz = vocabularyViewModel::closeQuiz
                    )
                }

                composable(ROUTE_SETTINGS) {
                    SettingsScreen(
                        uiState = appState,
                        onChangeNativeLanguage = appViewModel::setNativeLanguage,
                        onToggleSound = appViewModel::setSoundEnabled,
                        onToggleHaptics = appViewModel::setHapticsEnabled
                    )
                }
            }
        }
    }
}
