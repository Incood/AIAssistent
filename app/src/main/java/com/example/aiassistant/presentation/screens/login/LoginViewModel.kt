package com.example.aiassistant.presentation.screens.login

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aiassistant.R
import com.example.aiassistant.domain.usecases.auth.SignInUseCase
import com.example.aiassistant.domain.usecases.auth.SignInWithGoogleUseCase
import com.example.aiassistant.domain.usecases.auth.ValidateEmailUseCase
import com.example.aiassistant.domain.usecases.auth.ValidatePasswordUseCase
import com.example.aiassistant.presentation.screens.login.state.LoginEvent
import com.example.aiassistant.presentation.screens.login.state.LoginNavigationEvent
import com.example.aiassistant.presentation.screens.login.state.LoginUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val signInUseCase: SignInUseCase,
    private val signInWithGoogleUseCase: SignInWithGoogleUseCase,
    private val validateEmailUseCase: ValidateEmailUseCase,
    private val validatePasswordUseCase: ValidatePasswordUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    private val _navigationEvent = MutableSharedFlow<LoginNavigationEvent>()
    val navigationEvent = _navigationEvent.asSharedFlow()

    fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.EmailChanged     -> updateEmail(event.email)
            is LoginEvent.PasswordChanged  -> updatePassword(event.password)
            is LoginEvent.Retry            -> clearError()
            is LoginEvent.SignIn           -> signIn()

            is LoginEvent.NavigateToSignUp -> {
                viewModelScope.launch(Dispatchers.IO) {
                    _navigationEvent.emit(LoginNavigationEvent.NavigateToSignUp)
                }
            }
        }
    }

    private fun updateEmail(email: String) {
        _uiState.update { it.copy(email = email) }
        validateForm()
    }

    private fun updatePassword(password: String) {
        _uiState.update { it.copy(password = password) }
        validateForm()
    }

    private fun validateForm() {
        val emailValidation = validateEmailUseCase(_uiState.value.email)
        val passwordValidation = validatePasswordUseCase(_uiState.value.password)

        _uiState.update {
            it.copy(
                isFormValid = emailValidation.successful && passwordValidation.successful,
                emailError = emailValidation.errorMessage,
                passwordError = passwordValidation.errorMessage,
            )
        }
    }

    private fun signIn() {
        if (!_uiState.value.isFormValid) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = signInUseCase(_uiState.value.email, _uiState.value.password)

            result.fold(
                onSuccess = { _navigationEvent.emit(LoginNavigationEvent.NavigateToHome) },
                onFailure = { error ->
                    _uiState.update { it.copy(error = error.message ?: "Ошибка", isLoading = false) }
                }
            )
        }
    }

    fun signInWithGoogle(context: Context) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            val result = signInWithGoogleUseCase(context)

            _uiState.update { it.copy(isLoading = false) }

            result.fold(
                onSuccess = {
                    _navigationEvent.emit(LoginNavigationEvent.NavigateToHome)
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(error = error.message ?: context.getString(R.string.error_google_sign_in))
                    }
                }
            )
        }
    }

    private fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}