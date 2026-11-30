package com.example.ui

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.CompareArrows
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.rounded.Bookmarks
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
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
import com.example.R
import com.example.ui.screens.CareerDetailScreen
import com.example.ui.screens.CompareScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.MyPlanScreen
import com.example.ui.screens.PathfinderQuizScreen

object CareerRoutes {
    const val EXPLORE = "explore"
    const val QUIZ = "quiz"
    const val COMPARE = "compare"
    const val SAVED = "saved"
    const val DETAIL = "detail/{careerId}"

    fun detailRoute(careerId: String): String = "detail/$careerId"
}

private data class TopLevelDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val topDestinations = listOf(
    TopLevelDestination(
        route = CareerRoutes.EXPLORE,
        labelRes = R.string.nav_explore,
        selectedIcon = Icons.Rounded.Explore,
        unselectedIcon = Icons.Outlined.Explore,
        testTag = "nav_explore"
    ),
    TopLevelDestination(
        route = CareerRoutes.QUIZ,
        labelRes = R.string.nav_quiz,
        selectedIcon = Icons.Rounded.Psychology,
        unselectedIcon = Icons.Outlined.Psychology,
        testTag = "nav_quiz"
    ),
    TopLevelDestination(
        route = CareerRoutes.COMPARE,
        labelRes = R.string.nav_compare,
        selectedIcon = Icons.Rounded.CompareArrows,
        unselectedIcon = Icons.Outlined.CompareArrows,
        testTag = "nav_compare"
    ),
    TopLevelDestination(
        route = CareerRoutes.SAVED,
        labelRes = R.string.nav_saved,
        selectedIcon = Icons.Rounded.Bookmarks,
        unselectedIcon = Icons.Outlined.Bookmarks,
        testTag = "nav_saved"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CareerPathApp(
    viewModel: CareerViewModel = viewModel()
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val isDetailRoute = currentDestination?.route == CareerRoutes.DETAIL

    val exploreState by viewModel.exploreUiState.collectAsStateWithLifecycle()
    val quizState by viewModel.quizUiState.collectAsStateWithLifecycle()
    val compareState by viewModel.compareUiState.collectAsStateWithLifecycle()
    val myPlanState by viewModel.myPlanUiState.collectAsStateWithLifecycle()
    val aiInsightState by viewModel.aiInsightState.collectAsStateWithLifecycle()
    val selectedAiTopic by viewModel.selectedAiTopic.collectAsStateWithLifecycle()

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            topBar = {
                if (!isDetailRoute) {
                    CenterAlignedTopAppBar(
                        title = {
                            Text(
                                text = stringResource(id = R.string.app_name),
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                            containerColor = MaterialTheme.colorScheme.background
                        )
                    )
                }
            },
            bottomBar = {
                if (!useNavigationRail && !isDetailRoute) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        topDestinations.forEach { dest ->
                            val selected = currentDestination?.hierarchy?.any { it.route == dest.route } == true
                            val label = stringResource(id = dest.labelRes)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) },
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
                if (useNavigationRail && !isDetailRoute) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        topDestinations.forEach { dest ->
                            val selected = currentDestination?.hierarchy?.any { it.route == dest.route } == true
                            val label = stringResource(id = dest.labelRes)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = CareerRoutes.EXPLORE,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(CareerRoutes.EXPLORE) {
                        ExploreScreen(
                            state = exploreState,
                            onSearchChange = viewModel::updateSearchQuery,
                            onDomainSelected = viewModel::selectDomain,
                            onSortSelected = viewModel::selectSortOption,
                            onCareerClick = { id ->
                                viewModel.resetAiInsight()
                                navController.navigate(CareerRoutes.detailRoute(id))
                            },
                            onToggleBookmark = viewModel::toggleBookmark,
                            onLaunchQuizClick = { navigateTopLevel(CareerRoutes.QUIZ) }
                        )
                    }

                    composable(CareerRoutes.QUIZ) {
                        PathfinderQuizScreen(
                            state = quizState,
                            onSelectOption = viewModel::selectQuizOption,
                            onPreviousQuestion = viewModel::goToPreviousQuestion,
                            onRetakeQuiz = viewModel::retakeQuiz,
                            onOpenCareer = { id ->
                                viewModel.resetAiInsight()
                                navController.navigate(CareerRoutes.detailRoute(id))
                            }
                        )
                    }

                    composable(CareerRoutes.COMPARE) {
                        CompareScreen(
                            state = compareState,
                            onSelectLeft = viewModel::selectLeftCompareCareer,
                            onSelectRight = viewModel::selectRightCompareCareer,
                            onSwap = viewModel::swapCompareCareers,
                            onOpenCareer = { id ->
                                viewModel.resetAiInsight()
                                navController.navigate(CareerRoutes.detailRoute(id))
                            }
                        )
                    }

                    composable(CareerRoutes.SAVED) {
                        MyPlanScreen(
                            state = myPlanState,
                            isAiPlaceholderMode = viewModel.isAiPlaceholderMode,
                            onOpenCareer = { id ->
                                viewModel.resetAiInsight()
                                navController.navigate(CareerRoutes.detailRoute(id))
                            },
                            onRemoveBookmark = viewModel::toggleBookmark,
                            onExploreClick = { navigateTopLevel(CareerRoutes.EXPLORE) },
                            onTakeQuizClick = { navigateTopLevel(CareerRoutes.QUIZ) }
                        )
                    }

                    composable(
                        route = CareerRoutes.DETAIL,
                        arguments = listOf(navArgument("careerId") { type = NavType.StringType })
                    ) { entry ->
                        val careerId = entry.arguments?.getString("careerId").orEmpty()
                        val career = viewModel.getCareerById(careerId)
                        if (career != null) {
                            CareerDetailScreen(
                                career = career,
                                isBookmarked = career.id in exploreState.bookmarkedIds,
                                completedSteps = exploreState.completedMilestonesByCareer[career.id].orEmpty(),
                                existingNote = myPlanState.notesByCareer[career.id],
                                aiInsightState = aiInsightState,
                                selectedAiTopic = selectedAiTopic,
                                isAiPlaceholderMode = viewModel.isAiPlaceholderMode,
                                onBack = { navController.popBackStack() },
                                onToggleBookmark = { viewModel.toggleBookmark(career.id) },
                                onToggleMilestone = { step, completed ->
                                    viewModel.toggleMilestone(career.id, step, completed)
                                },
                                onSaveNote = { text, goal ->
                                    viewModel.saveCareerNote(career.id, text, goal)
                                },
                                onRequestAiInsight = { topic ->
                                    viewModel.loadAiMentorInsight(career, topic)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
