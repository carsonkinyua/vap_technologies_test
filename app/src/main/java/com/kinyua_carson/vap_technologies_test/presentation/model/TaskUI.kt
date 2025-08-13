package com.kinyua_carson.vap_technologies_test.presentation.model

import com.kinyua_carson.vap_technologies_test.domain.model.Task

data class TaskUI(
    val title: String,
    val description: String,
    val isCompleted: Boolean,
)

fun TaskUI.toTask(): Task {
    return Task(
        title = title,
        description = description,
        isCompleted = isCompleted,
    )
}
