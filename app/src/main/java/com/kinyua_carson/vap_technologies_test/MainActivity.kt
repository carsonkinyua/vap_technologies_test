package com.kinyua_carson.vap_technologies_test

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.kinyua_carson.vap_technologies_test.core.navigation.AppNavigation
import com.kinyua_carson.vap_technologies_test.presentation.MainViewModel
import com.kinyua_carson.vap_technologies_test.ui.theme.Vap_technologies_testTheme
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Vap_technologies_testTheme {
                val navController = rememberNavController()
                val viewModel = koinViewModel<MainViewModel>()

                AppNavigation(
                    navController = navController,
                    viewModel = viewModel,
                )
            }
        }
    }
}
