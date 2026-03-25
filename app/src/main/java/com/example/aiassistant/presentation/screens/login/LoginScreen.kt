package com.example.aiassistant.presentation.screens.login

import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.aiassistant.R
import com.example.aiassistant.presentation.screens.login.components.LoginContent
import com.example.aiassistant.presentation.screens.login.components.LoginTopBar
import com.example.aiassistant.presentation.screens.login.state.LoginEvent
import com.example.aiassistant.presentation.screens.login.state.LoginNavigationEvent

@Composable
fun LoginScreen(
    viewModel: LoginViewModel = hiltViewModel(),
    onNavigateToHome: () -> Unit,
    onNavigateToSignUp: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.error) {
        if (!uiState.error.isNullOrEmpty()) {
            snackbarHostState.showSnackbar(
                message = uiState.error!!,
                actionLabel = context.getString(R.string.repeat)
            )
            viewModel.onEvent(LoginEvent.Retry)
        }
    }

    LaunchedEffect(Unit) {
        viewModel.navigationEvent.collect { event ->
            when (event) {
                is LoginNavigationEvent.NavigateToHome -> onNavigateToHome()
                is LoginNavigationEvent.NavigateToSignUp -> onNavigateToSignUp()
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            LoginTopBar(onNavigateToSignUp = onNavigateToSignUp)
        }
    ) { paddingValues ->
        LoginContent(
            uiState = uiState,
            paddingValues = paddingValues,
            onEvent = viewModel::onEvent,
            onGoogleSignInClick = { viewModel.signInWithGoogle(context) }
        )
    }
}