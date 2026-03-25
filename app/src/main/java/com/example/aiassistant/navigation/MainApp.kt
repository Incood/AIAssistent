package com.example.aiassistant.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.aiassistant.data.datasource.FirebaseAuthDataSource

@Composable
fun MainApp(repository: FirebaseAuthDataSource) {
    val navController = rememberNavController()
    val startDestination = if (repository.isUserLoggedIn()) Routes.HOME else Routes.LOGIN

    Scaffold { paddingValues ->
        AppNavGraph(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(paddingValues)
        )
    }
}