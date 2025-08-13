package com.kinyua_carson.vap_technologies_test.presentation

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.kinyua_carson.vap_technologies_test.core.navigation.FAB_EXPLODE_BOUNDS_KEY

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SharedTransitionScope.MainScreen(
    modifier: Modifier = Modifier,
    state: MainUiState,
    animatedVisibilityScope: AnimatedVisibilityScope,
    onFabClick: () -> Unit,
    viewModel: MainViewModel,
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = onFabClick,
                modifier =
                    Modifier.sharedBounds(
                        sharedContentState =
                            rememberSharedContentState(
                                key = FAB_EXPLODE_BOUNDS_KEY,
                            ),
                        animatedVisibilityScope = animatedVisibilityScope,
                    ),
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Item",
                )
            }
        },
    ) { innerPadding ->
        TasksScreen(
            modifier = modifier.padding(innerPadding),
            state = state,
            onAction = viewModel::onAction,
        )
    }
}
