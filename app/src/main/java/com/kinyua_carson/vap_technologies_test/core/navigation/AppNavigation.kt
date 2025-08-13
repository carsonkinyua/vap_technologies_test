package com.kinyua_carson.vap_technologies_test.core.navigation

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.kinyua_carson.vap_technologies_test.presentation.AddTasksScreen
import com.kinyua_carson.vap_technologies_test.presentation.MainScreen
import com.kinyua_carson.vap_technologies_test.presentation.MainViewModel

const val FAB_EXPLODE_BOUNDS_KEY = "FAB_EXPLODE_BOUNDS_KEY"

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    viewModel: MainViewModel,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    SharedTransitionLayout {
        NavHost(
            navController = navController,
            startDestination = Screens.TasksScreen,
        ) {
            composable<Screens.TasksScreen> {
                MainScreen(
                    state = state,
                    animatedVisibilityScope = this,
                    onFabClick = {
                        navController.navigate(Screens.AddTaskScreen)
                    },
                    viewModel = viewModel,
                )
            }
            composable<Screens.AddTaskScreen> {
                AddTasksScreen(
                    modifier =
                        modifier.sharedBounds(
                            sharedContentState =
                                rememberSharedContentState(
                                    key = FAB_EXPLODE_BOUNDS_KEY,
                                ),
                            animatedVisibilityScope = this,
                        ),
                    viewModel = viewModel,
                    navController = navController,
                )
            }
        }
    }
}
