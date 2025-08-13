package com.kinyua_carson.vap_technologies_test.di

import com.kinyua_carson.vap_technologies_test.data.TasksRepositoryImpl
import com.kinyua_carson.vap_technologies_test.domain.TasksRepository
import com.kinyua_carson.vap_technologies_test.presentation.MainViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule =
    module {
        viewModelOf(::MainViewModel)
        single { TasksRepositoryImpl() }.bind<TasksRepository>()
    }
