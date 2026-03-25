package com.example.aiassistant.domain.usecases.home

import com.example.aiassistant.domain.repository.TokenRepository

class GetTokenUseCase(
    private val tokenRepository: TokenRepository
) {
    suspend operator fun invoke(): String = tokenRepository.getValidToken()
}