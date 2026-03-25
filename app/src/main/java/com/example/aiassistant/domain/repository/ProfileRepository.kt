package com.example.aiassistant.domain.repository

import com.example.aiassistant.domain.models.User
import kotlinx.coroutines.flow.Flow

interface ProfileRepository {
    suspend fun getCurrentUser(): User?
    suspend fun updateUserProfile(user: User): Result<Unit>
    suspend fun uploadProfileImage(imageBytes: ByteArray): Result<String>
    suspend fun signOut(): Result<Unit>
}