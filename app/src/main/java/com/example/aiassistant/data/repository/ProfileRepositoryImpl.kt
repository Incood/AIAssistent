package com.example.aiassistant.data.repository

import com.example.aiassistant.data.datasource.profile.ProfileDataSource
import com.example.aiassistant.domain.models.User
import com.example.aiassistant.domain.repository.ProfileRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProfileRepositoryImpl @Inject constructor(
    private val profileDataSource: ProfileDataSource
) : ProfileRepository {

    override suspend fun getCurrentUser(): User? = profileDataSource.getCurrentUser()

    override suspend fun updateUserProfile(user: User): Result<Unit> =
        profileDataSource.updateUserProfile(user)

    override suspend fun uploadProfileImage(imageBytes: ByteArray): Result<String> {
        TODO("Not yet implemented")
    }

    override suspend fun signOut(): Result<Unit> = profileDataSource.signOut()
}