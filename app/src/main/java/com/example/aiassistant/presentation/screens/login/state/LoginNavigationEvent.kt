package com.example.aiassistant.presentation.screens.login.state

sealed class LoginNavigationEvent {
    object NavigateToHome : LoginNavigationEvent()
    object NavigateToSignUp : LoginNavigationEvent()
}