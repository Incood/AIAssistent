package com.example.aiassistant.domain.repository

import android.content.Context
import com.example.aiassistant.domain.models.User

interface AuthRepository {

    suspend fun signInWithEmailAndPassword(email: String, password: String) : Result<User>
    suspend fun signInWithGoogle(context: Context) : Result<User>
    suspend fun signUpWithEmailAndPassword(email: String, password: String) : Result<User>
    suspend fun signOut(): Result<Unit>
    fun isUserAuthenticated(): Boolean
}