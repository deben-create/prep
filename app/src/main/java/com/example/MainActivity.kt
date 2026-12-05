package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.DemoExamCatalog
import com.example.data.ExamAttemptEntity
import com.example.ui.BottomNavTab
import com.example.ui.ExamScreenRoute
import com.example.ui.ExamViewModel
import com.example.ui.components.ExamBottomNavigationBar
import com.example.ui.components.ThemeSelectorDialog
import com.example.ui.screens.ActiveMcqExamScreen
import com.example.ui.screens.CategoryDetailScreen
import com.example.ui.screens.CurrentAffairsScreen
import com.example.ui.screens.ExamInstructionsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MockBoardSubCategoriesScreen
import com.example.ui.screens.MockDirectoryScreen
import com.example.ui.screens.NotificationsScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ProgressDashboardScreen
import com.example.ui.screens.PyqBoardListScreen
import com.example.ui.screens.PyqSelectBoardScreen
import com.example.ui.screens.QuestionPaletteScreen
import com.example.ui.screens.SavedQuestionsScreen
import com.example.ui.screens.ShopScreen
import com.example.ui.screens.SolutionsAndExplanationsScreen
import com.example.ui.screens.SubjectMockDetailScreen
import com.example.ui.screens.TestResultScreen
import com.example.ui.theme.AppThemeMode
import com.example.ui.theme.LocalExamPalette
import com.example.ui.theme.OdishaExamTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OdishaExamApp()
        }
    }
}

@Composable
fun OdishaExamApp(
    examViewModel: ExamViewModel = viewModel()
) {
    val papers by examViewModel.allPapers.collectAsStateWithLifecycle()
    val attempts by examViewModel.allAttempts.collectAsStateWithLifecycle()
    val bookmarkedQuestions by examViewModel.bookmarkedQuestions.collectAsStateWithLifecycle()
    val preferences by examViewModel.preferences.collectAsStateWithLifecycle()
    val navStack by examViewModel.navigationStack.collectAsStateWithLifecycle()
    val downloadingMap by examViewModel.downloadingProgressMap.collectAsStateWithLifecycle()
    val activeSession by examViewModel.activeSession.collectAsStateWithLifecycle()
    val lastAttempt by examViewModel.lastCompletedAttempt.collectAsStateWithLifecycle()
    val solutionsQuestions by examViewModel.solutionsQuestions.collectAsStateWithLifecycle()
    val showThemeDialog by examViewModel.showThemeDialog.collectAsStateWithLifecycle()

    val currentThemeMode = runCatching {
        AppThemeMode.valueOf(preferences?.themeModeName ?: AppThemeMode.PAPER_MODE.name)
    }.getOrDefault(AppThemeMode.PAPER_MODE)

    val currentRoute = navStack.lastOrNull() ?: ExamScreenRoute.Home
    val isDarkMode = currentThemeMode == AppThemeMode.DARK_SLATE
    val effectiveThemeMode = when {
        isDarkMode -> AppThemeMode.DARK_SLATE
        currentRoute is ExamScreenRoute.Home -> AppThemeMode.PAPER_MODE
        else -> AppThemeMode.EXAM_BLUE
    }

    BackHandler(enabled = navStack.size > 1) {
        examViewModel.navigateBack()
    }

    OdishaExamTheme(themeMode = effectiveThemeMode) {
        val palette = LocalExamPalette.current

        val selectedBottomTab = when (currentRoute) {
            is ExamScreenRoute.Home,
            is ExamScreenRoute.CurrentAffairs,
            is ExamScreenRoute.Notifications,
            is ExamScreenRoute.ProgressDashboard -> BottomNavTab.HOME
            is ExamScreenRoute.MockDirectory,
            is ExamScreenRoute.MockBoardSubCategories,
            is ExamScreenRoute.SubjectMockDetail,
            is ExamScreenRoute.CategoryDetail -> BottomNavTab.MOCK
            is ExamScreenRoute.PyqSelectBoard,
            is ExamScreenRoute.PyqBoardList -> BottomNavTab.PYQ
            is ExamScreenRoute.Shop -> BottomNavTab.SHOP
            is ExamScreenRoute.Profile,
            is ExamScreenRoute.SavedQuestions -> BottomNavTab.PROFILE
            else -> BottomNavTab.MOCK
        }

        val hideBottomBar = currentRoute is ExamScreenRoute.ExamInstructions ||
            currentRoute is ExamScreenRoute.ActiveExam ||
            currentRoute is ExamScreenRoute.QuestionPalette ||
            currentRoute is ExamScreenRoute.TestResult ||
            currentRoute is ExamScreenRoute.Solutions

        Scaffold(
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                if (!hideBottomBar) {
                    ExamBottomNavigationBar(
                        selectedTab = selectedBottomTab,
                        onSelectTab = { tab -> examViewModel.selectBottomTab(tab) }
                    )
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(palette.backgroundTop, palette.backgroundBottom)
                        )
                    )
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .padding(innerPadding)
            ) {
                when (val route = currentRoute) {
                    is ExamScreenRoute.Home -> {
                        HomeScreen(
                            themeMode = effectiveThemeMode,
                            papers = papers,
                            attempts = attempts,
                            downloadingMap = downloadingMap,
                            onThemeClick = { examViewModel.toggleDarkPaperMode() },
                            onOpenMock = { examViewModel.navigateTo(ExamScreenRoute.MockDirectory) },
                            onOpenPyq = { examViewModel.navigateTo(ExamScreenRoute.PyqSelectBoard) },
                            onOpenCurrentAffairs = { examViewModel.navigateTo(ExamScreenRoute.CurrentAffairs) },
                            onOpenNotifications = { examViewModel.navigateTo(ExamScreenRoute.Notifications) },
                            onOpenProgressDashboard = { examViewModel.navigateTo(ExamScreenRoute.ProgressDashboard) },
                            onDownloadPaper = { paperId -> examViewModel.downloadPaperForOffline(paperId) },
                            onAttendPaper = { paperId -> examViewModel.openExamInstructions(paperId) }
                        )
                    }

                    is ExamScreenRoute.MockDirectory -> {
                        MockDirectoryScreen(
                            themeMode = effectiveThemeMode,
                            papers = papers,
                            onBackClick = { examViewModel.navigateBack() },
                            onThemeClick = { examViewModel.toggleDarkPaperMode() },
                            onSelectBoard = { board ->
                                examViewModel.navigateTo(ExamScreenRoute.MockBoardSubCategories(board))
                            },
                            onSelectSubject = { subjectId ->
                                examViewModel.navigateTo(ExamScreenRoute.SubjectMockDetail(subjectId))
                            }
                        )
                    }

                    is ExamScreenRoute.MockBoardSubCategories -> {
                        MockBoardSubCategoriesScreen(
                            board = route.board,
                            themeMode = effectiveThemeMode,
                            papers = papers,
                            onBackClick = { examViewModel.navigateBack() },
                            onThemeClick = { examViewModel.toggleDarkPaperMode() },
                            onSelectCategory = { categoryId ->
                                examViewModel.navigateTo(ExamScreenRoute.CategoryDetail(categoryId))
                            }
                        )
                    }

                    is ExamScreenRoute.SubjectMockDetail -> {
                        SubjectMockDetailScreen(
                            subjectId = route.subjectId,
                            themeMode = effectiveThemeMode,
                            papers = papers,
                            downloadingMap = downloadingMap,
                            onBackClick = { examViewModel.navigateBack() },
                            onThemeClick = { examViewModel.toggleDarkPaperMode() },
                            onDownloadPaper = { paperId -> examViewModel.downloadPaperForOffline(paperId) },
                            onAttendPaper = { paperId -> examViewModel.openExamInstructions(paperId) },
                            onDeleteOfflinePaper = { paperId -> examViewModel.deleteOfflinePack(paperId) }
                        )
                    }

                    is ExamScreenRoute.CategoryDetail -> {
                        CategoryDetailScreen(
                            categoryId = route.categoryId,
                            themeMode = effectiveThemeMode,
                            papers = papers,
                            downloadingMap = downloadingMap,
                            onBackClick = { examViewModel.navigateBack() },
                            onThemeClick = { examViewModel.toggleDarkPaperMode() },
                            onDownloadPaper = { paperId -> examViewModel.downloadPaperForOffline(paperId) },
                            onAttendPaper = { paperId -> examViewModel.openExamInstructions(paperId) },
                            onDeleteOfflinePaper = { paperId -> examViewModel.deleteOfflinePack(paperId) },
                            onOpenBoardPyq = { board, filter ->
                                examViewModel.navigateTo(ExamScreenRoute.PyqBoardList(board, filter))
                            }
                        )
                    }

                    is ExamScreenRoute.PyqSelectBoard -> {
                        PyqSelectBoardScreen(
                            themeMode = effectiveThemeMode,
                            onBackClick = { examViewModel.navigateBack() },
                            onThemeClick = { examViewModel.toggleDarkPaperMode() },
                            onSelectBoard = { board ->
                                examViewModel.navigateTo(ExamScreenRoute.PyqBoardList(board))
                            }
                        )
                    }

                    is ExamScreenRoute.PyqBoardList -> {
                        PyqBoardListScreen(
                            board = route.board,
                            initialFilter = route.initialFilter,
                            themeMode = effectiveThemeMode,
                            papers = papers,
                            downloadingMap = downloadingMap,
                            onBackClick = { examViewModel.navigateBack() },
                            onThemeClick = { examViewModel.toggleDarkPaperMode() },
                            onDownloadPaper = { paperId -> examViewModel.downloadPaperForOffline(paperId) },
                            onStartPaper = { paperId -> examViewModel.openExamInstructions(paperId) }
                        )
                    }

                    is ExamScreenRoute.ExamInstructions -> {
                        val paper = papers.firstOrNull { it.paperId == route.paperId }
                            ?: DemoExamCatalog.initialDemoPapers().first()
                        ExamInstructionsScreen(
                            paper = paper,
                            themeMode = effectiveThemeMode,
                            downloadProgress = downloadingMap[paper.paperId],
                            onBackClick = { examViewModel.navigateBack() },
                            onThemeClick = { examViewModel.toggleDarkPaperMode() },
                            onDownloadClick = { examViewModel.downloadPaperForOffline(paper.paperId) },
                            onStartTestClick = { examViewModel.startExamSession(paper.paperId) }
                        )
                    }

                    is ExamScreenRoute.ActiveExam -> {
                        val session = activeSession
                        if (session != null) {
                            ActiveMcqExamScreen(
                                session = session,
                                themeMode = effectiveThemeMode,
                                showOdia = preferences?.showOdiaTranslation ?: false,
                                fontScale = preferences?.questionFontScale ?: 1.0f,
                                onBackClick = { examViewModel.navigateBack() },
                                onCycleThemeClick = { examViewModel.toggleDarkPaperMode() },
                                onOpenPaletteClick = {
                                    examViewModel.navigateTo(ExamScreenRoute.QuestionPalette(route.paperId))
                                },
                                onToggleFontSize = { examViewModel.cycleFontSize() },
                                onToggleOdiaLanguage = { examViewModel.toggleOdiaLanguage() },
                                onToggleBookmark = { qNum ->
                                    examViewModel.toggleBookmarkQuestion(route.paperId, qNum)
                                },
                                onSelectOption = { qNum, optIdx ->
                                    examViewModel.selectMcqOption(qNum, optIdx)
                                },
                                onPreviousClick = {
                                    examViewModel.goToQuestionIndex(session.currentQuestionIndex - 1)
                                },
                                onNextClick = {
                                    examViewModel.goToQuestionIndex(session.currentQuestionIndex + 1)
                                },
                                onSubmitExamClick = {
                                    examViewModel.submitCurrentExam()
                                }
                            )
                        }
                    }

                    is ExamScreenRoute.QuestionPalette -> {
                        val session = activeSession
                        if (session != null) {
                            QuestionPaletteScreen(
                                session = session,
                                themeMode = effectiveThemeMode,
                                onBackToTestClick = { examViewModel.navigateBack() },
                                onThemeClick = { examViewModel.toggleDarkPaperMode() },
                                onSelectQuestionIndex = { newIdx ->
                                    examViewModel.goToQuestionIndex(newIdx)
                                },
                                onSubmitExamClick = {
                                    examViewModel.submitCurrentExam()
                                }
                            )
                        }
                    }

                    is ExamScreenRoute.TestResult -> {
                        val attempt = lastAttempt ?: attempts.firstOrNull() ?: ExamAttemptEntity(
                            attemptId = 1L,
                            paperId = "DEMO_OSSC_CGLRE",
                            paperTitle = "CGLRE – 2023 (Prelims)",
                            board = "OSSC",
                            categoryId = "OSSC_CGLRE",
                            totalQuestions = 100,
                            correctCount = 76,
                            wrongCount = 24,
                            unattemptedCount = 0,
                            scaledScoreOutOf100 = 76,
                            accuracyPercent = 76,
                            timeTakenSeconds = 1800,
                            timestamp = System.currentTimeMillis(),
                            answersEncoded = "12:1"
                        )
                        TestResultScreen(
                            attempt = attempt,
                            themeMode = effectiveThemeMode,
                            onBackClick = { examViewModel.selectBottomTab(BottomNavTab.HOME) },
                            onThemeClick = { examViewModel.toggleDarkPaperMode() },
                            onViewSolutionsClick = {
                                examViewModel.openSolutionsForAttempt(attempt)
                            },
                            onRetakeTestClick = {
                                examViewModel.startExamSession(attempt.paperId, startAtQuestion12Demo = false)
                            }
                        )
                    }

                    is ExamScreenRoute.Solutions -> {
                        val attempt = lastAttempt ?: attempts.firstOrNull() ?: ExamAttemptEntity(
                            attemptId = 1L,
                            paperId = "DEMO_OSSC_CGLRE",
                            paperTitle = "CGLRE – 2023 (Prelims)",
                            board = "OSSC",
                            categoryId = "OSSC_CGLRE",
                            totalQuestions = 100,
                            correctCount = 76,
                            wrongCount = 24,
                            unattemptedCount = 0,
                            scaledScoreOutOf100 = 76,
                            accuracyPercent = 76,
                            timeTakenSeconds = 1800,
                            timestamp = System.currentTimeMillis(),
                            answersEncoded = "12:1"
                        )
                        val questions = solutionsQuestions.ifEmpty {
                            DemoExamCatalog.buildQuestionsForPaper(attempt.paperId)
                        }
                        SolutionsAndExplanationsScreen(
                            attempt = attempt,
                            questions = questions,
                            themeMode = effectiveThemeMode,
                            onBackClick = { examViewModel.navigateBack() },
                            onThemeClick = { examViewModel.toggleDarkPaperMode() }
                        )
                    }

                    is ExamScreenRoute.CurrentAffairs -> {
                        CurrentAffairsScreen(
                            themeMode = effectiveThemeMode,
                            papers = papers,
                            downloadingMap = downloadingMap,
                            onBackClick = { examViewModel.navigateBack() },
                            onThemeClick = { examViewModel.toggleDarkPaperMode() },
                            onDownloadPaper = { paperId -> examViewModel.downloadPaperForOffline(paperId) },
                            onAttendPaper = { paperId -> examViewModel.openExamInstructions(paperId) }
                        )
                    }

                    is ExamScreenRoute.Notifications -> {
                        NotificationsScreen(
                            themeMode = effectiveThemeMode,
                            papers = papers,
                            downloadingMap = downloadingMap,
                            onBackClick = { examViewModel.navigateBack() },
                            onThemeClick = { examViewModel.toggleDarkPaperMode() },
                            onDownloadPaper = { paperId -> examViewModel.downloadPaperForOffline(paperId) },
                            onAttendPaper = { paperId -> examViewModel.openExamInstructions(paperId) }
                        )
                    }

                    is ExamScreenRoute.Shop -> {
                        ShopScreen(
                            themeMode = effectiveThemeMode,
                            papers = papers,
                            downloadingMap = downloadingMap,
                            onBackClick = { examViewModel.navigateBack() },
                            onThemeClick = { examViewModel.toggleDarkPaperMode() },
                            onDownloadPaper = { paperId -> examViewModel.downloadPaperForOffline(paperId) },
                            onAttendPaper = { paperId -> examViewModel.openExamInstructions(paperId) }
                        )
                    }

                    is ExamScreenRoute.Profile -> {
                        ProfileScreen(
                            themeMode = effectiveThemeMode,
                            notificationsEnabled = preferences?.notificationsEnabled ?: true,
                            onBackClick = { examViewModel.navigateBack() },
                            onThemeClick = { examViewModel.toggleDarkPaperMode() },
                            onToggleNotifications = { enabled -> examViewModel.toggleNotifications(enabled) },
                            onOpenMyTestsAndReports = {
                                examViewModel.navigateTo(ExamScreenRoute.ProgressDashboard)
                            },
                            onOpenMyPurchases = {
                                examViewModel.navigateTo(ExamScreenRoute.Shop)
                            },
                            onOpenSavedQuestions = {
                                examViewModel.navigateTo(ExamScreenRoute.SavedQuestions)
                            }
                        )
                    }

                    is ExamScreenRoute.ProgressDashboard -> {
                        ProgressDashboardScreen(
                            themeMode = effectiveThemeMode,
                            papers = papers,
                            attempts = attempts,
                            bookmarkedCount = bookmarkedQuestions.size,
                            downloadingMap = downloadingMap,
                            onBackClick = { examViewModel.navigateBack() },
                            onThemeClick = { examViewModel.toggleDarkPaperMode() },
                            onDownloadAllClick = { examViewModel.downloadAllOfflinePacks() },
                            onDownloadPaper = { paperId -> examViewModel.downloadPaperForOffline(paperId) },
                            onAttendPaper = { paperId -> examViewModel.openExamInstructions(paperId) },
                            onDeleteOfflinePaper = { paperId -> examViewModel.deleteOfflinePack(paperId) },
                            onReviewAttempt = { attempt -> examViewModel.openSolutionsForAttempt(attempt) }
                        )
                    }

                    is ExamScreenRoute.SavedQuestions -> {
                        SavedQuestionsScreen(
                            themeMode = effectiveThemeMode,
                            bookmarkedQuestions = bookmarkedQuestions,
                            onBackClick = { examViewModel.navigateBack() },
                            onThemeClick = { examViewModel.toggleDarkPaperMode() }
                        )
                    }
                }

                if (showThemeDialog) {
                    ThemeSelectorDialog(
                        currentMode = effectiveThemeMode,
                        onSelectMode = { mode ->
                            examViewModel.setThemeMode(mode)
                        },
                        onDismiss = { examViewModel.setShowThemeSelector(false) }
                    )
                }
            }
        }
    }
}
