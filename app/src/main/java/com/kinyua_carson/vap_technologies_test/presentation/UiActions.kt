package com.kinyua_carson.vap_technologies_test.presentation

import com.kinyua_carson.vap_technologies_test.presentation.model.TaskUI

sealed interface UiActions {
    data class CompleteTask(var taskUI: TaskUI) : UiActions

    data class DeleteTask(var taskUI: TaskUI) : UiActions
}
