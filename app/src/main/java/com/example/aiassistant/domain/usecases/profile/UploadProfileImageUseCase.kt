package com.example.aiassistant.domain.usecases.profile

import com.example.aiassistant.domain.repository.ProfileRepository
import javax.inject.Inject

class UploadProfileImageUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) {
    suspend operator fun invoke(imageBytes: ByteArray): Result<String> =
        profileRepository.uploadProfileImage(imageBytes)
}