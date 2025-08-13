package com.kinyua_carson.vap_technologies_test.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.kinyua_carson.vap_technologies_test.core.navigation.Screens
import com.kinyua_carson.vap_technologies_test.presentation.components.CustomTextField
import com.kinyua_carson.vap_technologies_test.ui.theme.Vap_technologies_testTheme
import org.koin.compose.koinInject

@Composable
fun AddTasksScreen(
    modifier: Modifier = Modifier,
    viewModel: MainViewModel,
    navController: NavController,
) {
    var title by rememberSaveable { mutableStateOf("") }
    var description by rememberSaveable { mutableStateOf("") }

    Scaffold { innerPadding ->
        Column(
            modifier =
                modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp)
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            CustomTextField(
                value = title,
                onValueChange = { title = it },
                hintText = "Enter title here",
                maxLines = 1,
                modifier =
                    Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(MaterialTheme.colorScheme.inverseOnSurface)
                        .fillMaxWidth()
                        .padding(16.dp),
            )

            Spacer(Modifier.height(8.dp))

            CustomTextField(
                value = description,
                onValueChange = { description = it },
                hintText = "Enter description here",
                maxLines = 4,
                modifier =
                    Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(MaterialTheme.colorScheme.inverseOnSurface)
                        .fillMaxWidth()
                        .padding(16.dp),
            )

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {
                    viewModel.addTask(title, description)
                    navController.navigate(Screens.TasksScreen) {
                        popUpTo(Screens.TasksScreen)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
            ) {
                Text(
                    text = "Add Task",
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun AddTasksScreenPreview() {
    Vap_technologies_testTheme {
        AddTasksScreen(
            modifier =
                Modifier
                    .background(MaterialTheme.colorScheme.background),
            viewModel = koinInject(),
            navController = rememberNavController(),
        )
    }
}
