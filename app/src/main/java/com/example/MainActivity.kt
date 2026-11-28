package com.example

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.domain.model.GameId
import com.example.ui.screens.BengaliAlphabetScreen
import com.example.ui.screens.BookLibraryScreen
import com.example.ui.screens.BookReaderScreen
import com.example.ui.screens.EnglishAlphabetScreen
import com.example.ui.screens.GamesHubScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MathLabScreen
import com.example.ui.screens.NumbersScreen
import com.example.ui.screens.ParentModeScreen
import com.example.ui.screens.PoemsScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.StoriesScreen
import com.example.ui.screens.VideosScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.screens.WorldExplorerScreen
import com.example.ui.theme.ProthomShikkhaTheme
import com.example.ui.viewmodel.AppViewModel

object Routes {
    const val SPLASH = "splash"
    const val WELCOME = "welcome"
    const val HOME = "home"
    const val LIBRARY = "library"
    const val BOOK_READER = "book_reader/{bookId}/{chapterIdx}/{pageIdx}"
    const val BENGALI_ALPHABET = "bengali_alphabet"
    const val ENGLISH_ALPHABET = "english_alphabet"
    const val NUMBERS = "numbers"
    const val MATH = "math"
    const val WORLD = "world/{categoryId}"
    const val STORIES = "stories"
    const val POEMS = "poems"
    const val VIDEOS = "videos"
    const val GAMES = "games"
    const val GAME_TRACE = "games_trace/{gameId}/{glyph}"
    const val QUIZ = "quiz"
    const val PROGRESS = "progress"
    const val PARENT = "parent"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProthomShikkhaTheme {
                ProthomShikkhaNavHost()
            }
        }
    }
}

@Composable
fun ProthomShikkhaNavHost(viewModel: AppViewModel = viewModel()) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val voiceState by viewModel.voiceState.collectAsStateWithLifecycle()
    val preloadStatus by viewModel.preloadStatus.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(
                animationsEnabled = uiState.settings.animationsEnabled,
                onFinished = {
                    navController.navigate(Routes.WELCOME) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.WELCOME) {
            WelcomeScreen(
                selectedLanguage = uiState.language,
                selectedAgeGroup = uiState.ageGroup,
                onSelectLanguage = viewModel::setLanguage,
                onSelectAgeGroup = viewModel::setAgeGroup,
                onStartLearning = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.WELCOME) { inclusive = false }
                    }
                },
                onOpenParentMode = { navController.navigate(Routes.PARENT) }
            )
        }

        composable(Routes.HOME) {
            HomeScreen(
                uiState = uiState,
                onNavigate = { route -> navController.navigate(route) },
                onOpenParentMode = { navController.navigate(Routes.PARENT) }
            )
        }

        composable(Routes.LIBRARY) {
            BookLibraryScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onOpenBook = { bookId, chIdx, pgIdx ->
                    navController.navigate("book_reader/$bookId/$chIdx/$pgIdx")
                },
                onDownloadBook = viewModel::startOrResumeDownload
            )
        }

        composable(
            route = Routes.BOOK_READER,
            arguments = listOf(
                navArgument("bookId") { type = NavType.StringType },
                navArgument("chapterIdx") { type = NavType.IntType },
                navArgument("pageIdx") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val bookId = backStackEntry.arguments?.getString("bookId") ?: "book_bornomala"
            val chIdx = backStackEntry.arguments?.getInt("chapterIdx") ?: 0
            val pgIdx = backStackEntry.arguments?.getInt("pageIdx") ?: 0
            BookReaderScreen(
                bookId = bookId,
                initialChapterIndex = chIdx,
                initialPageIndex = pgIdx,
                uiState = uiState,
                voiceState = voiceState,
                preloadStatus = preloadStatus,
                onBack = { navController.popBackStack() },
                onPreparePages = viewModel::prepareBookPages,
                onSpeakTouchElement = viewModel::speakTouchItem,
                onStartPageNarration = viewModel::startPageNarration,
                onPauseNarration = viewModel::pauseNarration,
                onResumeNarration = viewModel::resumeNarration,
                onReplayVoice = viewModel::replayVoice,
                onStopVoice = viewModel::stopVoice,
                onToggleBookmark = viewModel::toggleBookmark,
                onSaveReadingPosition = viewModel::saveReadingPosition
            )
        }

        composable(Routes.BENGALI_ALPHABET) {
            BengaliAlphabetScreen(
                uiState = uiState,
                voiceState = voiceState,
                onBack = { navController.popBackStack() },
                onSpeakItem = { id, text, audioId -> viewModel.speakTouchItem(id, text, false, audioId) },
                onMarkLearned = { itemId -> viewModel.markLearned(itemId, "bengali", 1) },
                onOpenTracing = { glyph ->
                    navController.navigate("games_trace/${GameId.ALPHABET_TRACING.id}/${Uri.encode(glyph)}")
                },
                onOpenQuiz = { navController.navigate(Routes.QUIZ) }
            )
        }

        composable(Routes.ENGLISH_ALPHABET) {
            EnglishAlphabetScreen(
                uiState = uiState,
                voiceState = voiceState,
                onBack = { navController.popBackStack() },
                onSpeakItem = { id, text, isEn, audioId -> viewModel.speakTouchItem(id, text, isEn, audioId) },
                onMarkLearned = { itemId -> viewModel.markLearned(itemId, "english", 1) },
                onOpenTracing = { glyph ->
                    navController.navigate("games_trace/${GameId.ALPHABET_TRACING.id}/${Uri.encode(glyph)}")
                }
            )
        }

        composable(Routes.NUMBERS) {
            NumbersScreen(
                uiState = uiState,
                voiceState = voiceState,
                onBack = { navController.popBackStack() },
                onSpeakItem = { id, text, isEn -> viewModel.speakTouchItem(id, text, isEn) },
                onMarkLearned = { itemId -> viewModel.markLearned(itemId, "numbers", 1) },
                onOpenTracing = { glyph ->
                    navController.navigate("games_trace/${GameId.NUMBER_TRACING.id}/${Uri.encode(glyph)}")
                }
            )
        }

        composable(Routes.MATH) {
            MathLabScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onSpeakText = { id, text -> viewModel.speakTouchItem(id, text, false) },
                onEarnedStar = { id -> viewModel.markLearned(id, "math", 1) }
            )
        }

        composable(
            route = Routes.WORLD,
            arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
        ) { backStackEntry ->
            val catId = backStackEntry.arguments?.getString("categoryId") ?: "colors"
            WorldExplorerScreen(
                initialCategoryId = catId,
                uiState = uiState,
                voiceState = voiceState,
                onBack = { navController.popBackStack() },
                onSpeakItem = { id, text, isEn -> viewModel.speakTouchItem(id, text, isEn) },
                onMarkLearned = { itemId -> viewModel.markLearned(itemId, "world", 1) }
            )
        }

        composable(Routes.STORIES) {
            StoriesScreen(
                uiState = uiState,
                voiceState = voiceState,
                onBack = { navController.popBackStack() },
                onSpeakSegment = { id, text -> viewModel.speakTouchItem(id, text, false) },
                onStartFullNarration = viewModel::startPageNarration,
                onPauseNarration = viewModel::pauseNarration,
                onResumeNarration = viewModel::resumeNarration,
                onReplayVoice = viewModel::replayVoice,
                onStopVoice = viewModel::stopVoice,
                onMarkLearned = { id -> viewModel.markLearned(id, "stories", 2) },
                onOpenQuiz = { navController.navigate(Routes.QUIZ) }
            )
        }

        composable(Routes.POEMS) {
            PoemsScreen(
                uiState = uiState,
                voiceState = voiceState,
                onBack = { navController.popBackStack() },
                onSpeakLine = { id, text, isEn -> viewModel.speakTouchItem(id, text, isEn) },
                onStartFullPoem = viewModel::startPageNarration,
                onPauseNarration = viewModel::pauseNarration,
                onResumeNarration = viewModel::resumeNarration,
                onReplayVoice = viewModel::replayVoice,
                onStopVoice = viewModel::stopVoice,
                onMarkLearned = { id -> viewModel.markLearned(id, "poems", 2) }
            )
        }

        composable(Routes.VIDEOS) {
            VideosScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onSpeakScene = { id, text, isEn -> viewModel.speakTouchItem(id, text, isEn) },
                onStopVoice = viewModel::stopVoice,
                onDownloadVideoPack = viewModel::startOrResumeDownload,
                onMarkWatched = { id -> viewModel.markLearned(id, "videos", 2) }
            )
        }

        composable(Routes.GAMES) {
            GamesHubScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onSpeakText = { id, text, isEn -> viewModel.speakTouchItem(id, text, isEn) },
                onRecordGameScore = viewModel::recordGameResult
            )
        }

        composable(
            route = Routes.GAME_TRACE,
            arguments = listOf(
                navArgument("gameId") { type = NavType.StringType },
                navArgument("glyph") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val gameId = backStackEntry.arguments?.getString("gameId") ?: GameId.ALPHABET_TRACING.id
            val glyph = Uri.decode(backStackEntry.arguments?.getString("glyph") ?: "অ")
            GamesHubScreen(
                initialGameId = gameId,
                initialTraceGlyph = glyph,
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onSpeakText = { id, text, isEn -> viewModel.speakTouchItem(id, text, isEn) },
                onRecordGameScore = viewModel::recordGameResult
            )
        }

        composable(Routes.QUIZ) {
            QuizScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onSpeakText = { id, text, isEn -> viewModel.speakTouchItem(id, text, isEn) },
                onRecordQuizAttempt = viewModel::recordQuizAttempt
            )
        }

        composable(Routes.PROGRESS) {
            ProgressScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.PARENT) {
            ParentModeScreen(
                uiState = uiState,
                voiceState = voiceState,
                onBack = { navController.popBackStack() },
                onUpdateSettings = viewModel::updateParentSettings,
                onTestVoice = { text, isEn -> viewModel.speakTouchItem("parent_test", text, isEn) },
                onDownloadAll = viewModel::downloadAllPending,
                onStartOrResumeDownload = viewModel::startOrResumeDownload,
                onPauseDownload = viewModel::pauseDownload,
                onCancelDownload = viewModel::cancelDownload,
                onDeleteDownload = viewModel::deleteDownload,
                onVerifyPack = viewModel::verifyPackIntegrity,
                onResetProgress = viewModel::resetAllProgress
            )
        }
    }
}
