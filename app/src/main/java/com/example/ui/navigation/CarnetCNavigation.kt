package com.example.ui.navigation

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.CarnetCApplication
import com.example.data.model.ExamMode
import com.example.ui.screens.ExamsHubScreen
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LessonDetailScreen
import com.example.ui.screens.LessonsScreen
import com.example.ui.screens.ProgressAndCheatSheetScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.viewmodel.DashboardViewModelFactory
import com.example.ui.viewmodel.LessonStudyViewModel
import com.example.ui.viewmodel.LessonStudyViewModelFactory
import com.example.ui.viewmodel.MainDashboardViewModel
import com.example.ui.viewmodel.QuizViewModel
import com.example.ui.viewmodel.QuizViewModelFactory

object CarnetCRoutes {
    const val HOME = "home"
    const val LESSONS = "lessons"
    const val EXAMS = "exams"
    const val PROGRESS = "progress"
    const val LESSON_DETAIL = "lesson_detail/{lessonId}"
    const val FLASHCARDS = "flashcards/{lessonId}"
    const val QUIZ = "quiz/{mode}?lessonId={lessonId}"

    fun lessonDetail(lessonId: Int) = "lesson_detail/$lessonId"
    fun flashcards(lessonId: Int) = "flashcards/$lessonId"
    fun quiz(mode: ExamMode, lessonId: Int? = null): String {
        return if (lessonId != null) {
            "quiz/${mode.name}?lessonId=$lessonId"
        } else {
            "quiz/${mode.name}"
        }
    }
}

private data class TopDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val topDestinations = listOf(
    TopDestination(
        route = CarnetCRoutes.HOME,
        label = "Inicio",
        selectedIcon = Icons.Rounded.Home,
        unselectedIcon = Icons.Outlined.Home,
        testTag = "nav_home"
    ),
    TopDestination(
        route = CarnetCRoutes.LESSONS,
        label = "Temario",
        selectedIcon = Icons.AutoMirrored.Rounded.MenuBook,
        unselectedIcon = Icons.AutoMirrored.Outlined.MenuBook,
        testTag = "nav_lessons"
    ),
    TopDestination(
        route = CarnetCRoutes.EXAMS,
        label = "Tests",
        selectedIcon = Icons.Rounded.Quiz,
        unselectedIcon = Icons.Outlined.Quiz,
        testTag = "nav_exams"
    ),
    TopDestination(
        route = CarnetCRoutes.PROGRESS,
        label = "Progreso",
        selectedIcon = Icons.Rounded.BarChart,
        unselectedIcon = Icons.Outlined.BarChart,
        testTag = "nav_progress"
    )
)

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun CarnetCAppRoot() {
    val context = LocalContext.current
    val repository = (context.applicationContext as CarnetCApplication).repository
    val dashboardViewModel: MainDashboardViewModel = viewModel(
        factory = DashboardViewModelFactory(repository)
    )
    val dashboardState by dashboardViewModel.uiState.collectAsStateWithLifecycle()

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val isTopLevel = topDestinations.any { dest ->
        currentDestination?.hierarchy?.any { it.route == dest.route } == true
    }

    val navigateTopLevel: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (isTopLevel && !useNavRail) {
                    NavigationBar {
                        topDestinations.forEach { dest ->
                            val selected = currentDestination?.hierarchy?.any { it.route == dest.route } == true
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = { Text(dest.label) },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isTopLevel && useNavRail) {
                    NavigationRail {
                        topDestinations.forEach { dest ->
                            val selected = currentDestination?.hierarchy?.any { it.route == dest.route } == true
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = { Text(dest.label) },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = CarnetCRoutes.HOME,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(CarnetCRoutes.HOME) {
                        HomeScreen(
                            uiState = dashboardState,
                            onStartQuiz = { mode, lessonId ->
                                navController.navigate(CarnetCRoutes.quiz(mode, lessonId))
                            },
                            onOpenLesson = { lessonId ->
                                navController.navigate(CarnetCRoutes.lessonDetail(lessonId))
                            },
                            onOpenFlashcards = { lessonId ->
                                navController.navigate(CarnetCRoutes.flashcards(lessonId))
                            },
                            onViewAllLessons = {
                                navigateTopLevel(CarnetCRoutes.LESSONS)
                            }
                        )
                    }

                    composable(CarnetCRoutes.LESSONS) {
                        LessonsScreen(
                            uiState = dashboardState,
                            onOpenLesson = { lessonId ->
                                navController.navigate(CarnetCRoutes.lessonDetail(lessonId))
                            },
                            onOpenFlashcards = { lessonId ->
                                navController.navigate(CarnetCRoutes.flashcards(lessonId))
                            },
                            onStartLessonTest = { mode, lessonId ->
                                navController.navigate(CarnetCRoutes.quiz(mode, lessonId))
                            }
                        )
                    }

                    composable(CarnetCRoutes.EXAMS) {
                        ExamsHubScreen(
                            uiState = dashboardState,
                            onStartQuiz = { mode ->
                                navController.navigate(CarnetCRoutes.quiz(mode, null))
                            }
                        )
                    }

                    composable(CarnetCRoutes.PROGRESS) {
                        ProgressAndCheatSheetScreen(
                            uiState = dashboardState,
                            onResetProgress = { dashboardViewModel.resetAllProgress() }
                        )
                    }

                    composable(
                        route = CarnetCRoutes.LESSON_DETAIL,
                        arguments = listOf(navArgument("lessonId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val lessonId = backStackEntry.arguments?.getInt("lessonId") ?: 1
                        val lessonVm: LessonStudyViewModel = viewModel(
                            key = "lesson_detail_$lessonId",
                            factory = LessonStudyViewModelFactory(repository, lessonId)
                        )
                        val lessonState by lessonVm.uiState.collectAsStateWithLifecycle()

                        LessonDetailScreen(
                            uiState = lessonState,
                            onBack = { navController.popBackStack() },
                            onOpenFlashcards = {
                                navController.navigate(CarnetCRoutes.flashcards(lessonId))
                            },
                            onStartTest = {
                                navController.navigate(CarnetCRoutes.quiz(ExamMode.LESSON, lessonId))
                            }
                        )
                    }

                    composable(
                        route = CarnetCRoutes.FLASHCARDS,
                        arguments = listOf(navArgument("lessonId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val lessonId = backStackEntry.arguments?.getInt("lessonId") ?: 1
                        val lessonVm: LessonStudyViewModel = viewModel(
                            key = "flashcards_$lessonId",
                            factory = LessonStudyViewModelFactory(repository, lessonId)
                        )
                        val lessonState by lessonVm.uiState.collectAsStateWithLifecycle()

                        FlashcardsScreen(
                            uiState = lessonState,
                            onBack = { navController.popBackStack() },
                            onToggleFlip = { lessonVm.toggleFlip() },
                            onToggleFilter = { lessonVm.toggleFilter() },
                            onPrevCard = { lessonVm.prevCard() },
                            onNextCard = { total -> lessonVm.nextCard(total) },
                            onMarkMastery = { cardId, level, total ->
                                lessonVm.markCardMastery(cardId, level, total)
                            },
                            onStartLessonTest = {
                                navController.navigate(CarnetCRoutes.quiz(ExamMode.LESSON, lessonId)) {
                                    popUpTo(CarnetCRoutes.flashcards(lessonId)) { inclusive = true }
                                }
                            }
                        )
                    }

                    composable(
                        route = CarnetCRoutes.QUIZ,
                        arguments = listOf(
                            navArgument("mode") { type = NavType.StringType },
                            navArgument("lessonId") {
                                type = NavType.IntType
                                defaultValue = -1
                            }
                        )
                    ) { backStackEntry ->
                        val modeStr = backStackEntry.arguments?.getString("mode") ?: ExamMode.OFFICIAL_SIM.name
                        val mode = runCatching { ExamMode.valueOf(modeStr) }.getOrDefault(ExamMode.OFFICIAL_SIM)
                        val rawLessonId = backStackEntry.arguments?.getInt("lessonId") ?: -1
                        val lessonId = if (rawLessonId > 0) rawLessonId else null

                        val quizVm: QuizViewModel = viewModel(
                            key = "quiz_${mode.name}_$rawLessonId",
                            factory = QuizViewModelFactory(repository, mode, lessonId)
                        )
                        val quizState by quizVm.uiState.collectAsStateWithLifecycle()

                        QuizScreen(
                            uiState = quizState,
                            onExit = { navController.popBackStack() },
                            onSelectOption = { idx -> quizVm.selectOption(idx) },
                            onGoToQuestion = { idx -> quizVm.goToQuestion(idx) },
                            onPrevQuestion = { quizVm.previousQuestion() },
                            onNextQuestion = { quizVm.nextQuestion() },
                            onToggleImmediateCorrection = { quizVm.toggleImmediateCorrection() },
                            onFinishExam = { quizVm.finishExam() },
                            onRetry = { quizVm.loadQuiz() },
                            onOpenNextLesson = { nextId ->
                                navController.navigate(CarnetCRoutes.lessonDetail(nextId)) {
                                    popUpTo(CarnetCRoutes.LESSONS)
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
