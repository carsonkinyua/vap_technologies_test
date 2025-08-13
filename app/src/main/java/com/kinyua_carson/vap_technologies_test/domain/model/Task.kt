package com.kinyua_carson.vap_technologies_test.domain.model

import com.kinyua_carson.vap_technologies_test.data.models.TaskData
import com.kinyua_carson.vap_technologies_test.presentation.model.TaskUI

data class Task(
    val title: String,
    val description: String,
    val isCompleted: Boolean,
)

fun Task.toTaskUI(): TaskUI {
    return TaskUI(
        title = title,
        description = description,
        isCompleted = isCompleted,
    )
}

fun Task.toTaskData(): TaskData {
    return TaskData(
        title = title,
        description = description,
        isCompleted = isCompleted,
    )
}
