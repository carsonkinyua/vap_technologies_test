package com.kinyua_carson.vap_technologies_test.domain

import com.kinyua_carson.vap_technologies_test.domain.model.Task
import kotlinx.coroutines.flow.Flow

interface TasksRepository {
    suspend fun getAllTasks(): Flow<List<Task>>

    suspend fun addTask(task: Task)

    suspend fun deleteTask(task: Task)

    suspend fun updateTask(task: Task)

    suspend fun deleteAllTask()
}
