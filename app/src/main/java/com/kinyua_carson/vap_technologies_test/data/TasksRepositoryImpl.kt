package com.kinyua_carson.vap_technologies_test.data

import com.kinyua_carson.vap_technologies_test.data.models.TaskData
import com.kinyua_carson.vap_technologies_test.data.models.toTask
import com.kinyua_carson.vap_technologies_test.domain.TasksRepository
import com.kinyua_carson.vap_technologies_test.domain.model.Task
import com.kinyua_carson.vap_technologies_test.domain.model.toTaskData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

val tasks = mutableListOf<TaskData>()

class TasksRepositoryImpl() : TasksRepository {
    private val tasksFlow = MutableStateFlow<List<TaskData>>(emptyList())

    override suspend fun getAllTasks(): Flow<List<Task>> {
        return tasksFlow.asStateFlow().map { taskDataList ->
            taskDataList.map { taskData -> taskData.toTask() }
        }
    }

    override suspend fun addTask(task: Task) {
        withContext(Dispatchers.Default) {
            val taskData = task.toTaskData()
            tasks.add(taskData)
            tasksFlow.value = ArrayList(tasks)
        }
    }

    override suspend fun deleteTask(task: Task) {
        withContext(Dispatchers.Default) {
            val removed = tasks.removeIf { it.title == task.title }
            if (removed) {
                tasksFlow.value = ArrayList(tasks)
            }
        }
    }

    override suspend fun updateTask(task: Task) {
        withContext(Dispatchers.Default) {
            val taskData = task.toTaskData()
            val index = tasks.indexOfFirst { it.title == task.title }

            tasks[index] = taskData
            tasksFlow.value = ArrayList(tasks)
        }
    }

    override suspend fun deleteAllTask() {
        withContext(Dispatchers.Default) {
            if (tasks.isNotEmpty()) {
                tasks.clear()
                tasksFlow.value = ArrayList(tasks)
            }
        }
    }
}
