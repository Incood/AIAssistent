package com.example.aiassistant.domain.usecases.profile

import com.example.aiassistant.domain.models.User
import com.example.aiassistant.domain.repository.ProfileRepository
import javax.inject.Inject

class UpdateUserProfileUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) {
    suspend operator fun invoke(user: User): Result<Unit> = profileRepository.updateUserProfile(user)
}