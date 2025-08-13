package com.kinyua_carson.vap_technologies_test.data.models

import com.kinyua_carson.vap_technologies_test.domain.model.Task

// TaskData represents the data associated with a task in the data layer.
// Suffix this class name with:
//  - "DTO" when it's used for network calls.
//  - "Entity" when it's used to represent a table in the Room Database.

data class TaskData(
    val title: String,
    val description: String,
    val isCompleted: Boolean,
)

fun TaskData.toTask(): Task {
    return Task(
        title = title,
        description = description,
        isCompleted = isCompleted,
    )
}
