package com.kinyua_carson.vap_technologies_test.presentation

import com.kinyua_carson.vap_technologies_test.presentation.model.TaskUI

data class MainUiState(
    val tasks: List<TaskUI> = emptyList(),
)
