package com.example.aiassistant.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.aiassistant.data.datasource.FirebaseAuthDataSource
import com.example.aiassistant.navigation.MainApp
import com.example.aiassistant.presentation.ui.theme.AIAssistantTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var authDataSource: FirebaseAuthDataSource

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AIAssistantTheme {
                MainApp(authDataSource)
            }
        }
    }
}