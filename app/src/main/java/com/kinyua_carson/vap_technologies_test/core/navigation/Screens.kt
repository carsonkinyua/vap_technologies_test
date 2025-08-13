package com.kinyua_carson.vap_technologies_test.core.navigation

import kotlinx.serialization.Serializable

sealed interface Screens {
    @Serializable
    data object TasksScreen : Screens

    @Serializable
    data object AddTaskScreen : Screens
}
