package com.example.aiassistant.presentation.screens.home.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ErrorSnackbar(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Snackbar(
        modifier = modifier,
        action = {
            TextButton(onClick = onRetry) {
                Text("Retry")
            }
        }
    ) {
        Text(message)
    }
}