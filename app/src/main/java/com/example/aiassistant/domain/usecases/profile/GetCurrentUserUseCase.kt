package com.example.aiassistant.domain.usecases.profile

import com.example.aiassistant.domain.models.User
import com.example.aiassistant.domain.repository.ProfileRepository
import javax.inject.Inject

class GetCurrentUserUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) {
    suspend operator fun invoke(): User? = profileRepository.getCurrentUser()
}