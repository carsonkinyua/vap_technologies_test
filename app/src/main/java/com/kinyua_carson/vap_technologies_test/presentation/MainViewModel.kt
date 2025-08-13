package com.kinyua_carson.vap_technologies_test.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kinyua_carson.vap_technologies_test.domain.TasksRepository
import com.kinyua_carson.vap_technologies_test.domain.model.Task
import com.kinyua_carson.vap_technologies_test.domain.model.toTaskUI
import com.kinyua_carson.vap_technologies_test.presentation.model.TaskUI
import com.kinyua_carson.vap_technologies_test.presentation.model.toTask
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(
    private val repository: TasksRepository,
) : ViewModel() {
    private var _state = MutableStateFlow(MainUiState())
    val state = _state.asStateFlow()

    init {
        getTasks()
    }

    fun onAction(action: UiActions) {
        when (action) {
            is UiActions.CompleteTask -> {
                viewModelScope.launch {
                    val updatedTask = action.taskUI.copy(isCompleted = !action.taskUI.isCompleted)
                    repository.updateTask(updatedTask.toTask())
                }
            }

            is UiActions.DeleteTask -> {
                deleteTask(action.taskUI)
            }
        }
    }

    fun getTasks() {
        viewModelScope.launch {
            repository.getAllTasks().collect { tasks ->
                _state.update {
                    it.copy(
                        tasks =
                            tasks.map { task ->
                                task.toTaskUI()
                            },
                    )
                }
            }
        }
    }

    fun addTask(
        title: String,
        description: String,
    ) {
        viewModelScope.launch {
            val task =
                Task(
                    title = title,
                    description = description,
                    isCompleted = false,
                )

            repository.addTask(task)
        }
    }

    fun deleteTask(taskUI: TaskUI) {
        viewModelScope.launch {
            repository.deleteTask(taskUI.toTask())
        }
    }

    fun deleteAllTasks() {
        viewModelScope.launch {
            repository.deleteAllTask()
        }
    }
}
