package com.kinyua_carson.vap_technologies_test.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kinyua_carson.vap_technologies_test.presentation.components.TaskItem

@Composable
fun TasksScreen(
    modifier: Modifier = Modifier,
    state: MainUiState,
    onAction: (UiActions) -> Unit,
) {
    if (state.tasks.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "No tasks here!",
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp,
            )
        }
    } else {
        LazyColumn(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .windowInsetsPadding(WindowInsets.statusBars),
        ) {
            items(state.tasks) { taskUi ->
                TaskItem(
                    taskUI = taskUi,
                    onRadioButtonClick = {
                        onAction(UiActions.CompleteTask(taskUi))
                    },
                    onDeleteClick = {
                        onAction(UiActions.DeleteTask(taskUi))
                    },
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}
