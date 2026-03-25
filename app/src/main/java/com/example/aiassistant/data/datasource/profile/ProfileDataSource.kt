package com.example.aiassistant.data.datasource.profile

import com.example.aiassistant.domain.models.User

interface ProfileDataSource {
    suspend fun getCurrentUser(): User?
    suspend fun updateUserProfile(user: User): Result<Unit>
    suspend fun signOut(): Result<Unit>
}