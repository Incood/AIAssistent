package com.example.aiassistant.presentation.screens.registration.state

sealed class RegistrationNavigationEvent {
    object NavigateToHome : RegistrationNavigationEvent()
    object NavigateToLogin : RegistrationNavigationEvent()
}