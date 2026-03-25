package com.example.aiassistant.domain.usecases.auth

import android.content.Context
import com.example.aiassistant.domain.models.User
import com.example.aiassistant.domain.repository.AuthRepository
import com.example.aiassistant.domain.repository.NetworkRepository
import javax.inject.Inject

class SignInWithGoogleUseCase @Inject constructor(
    private val authRepository: AuthRepository,
    private val networkRepository: NetworkRepository
) {

    suspend operator fun invoke(context: Context): Result<User> {
        if (!networkRepository.isNetworkAvailable()) {
            return Result.failure(Exception("Отсутствует подключение к интернету"))
        }
        return authRepository.signInWithGoogle(context)
    }
}