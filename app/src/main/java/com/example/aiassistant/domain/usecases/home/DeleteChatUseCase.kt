package com.example.aiassistant.domain.usecases.home

import com.example.aiassistant.domain.repository.HomeRepository

class DeleteChatUseCase(
    private val repository: HomeRepository
) {
    suspend operator fun invoke(chatId: String): Result<Unit> {
        return try {
            if (chatId.isBlank()) {
                Result.failure(IllegalArgumentException("Chat ID cannot be empty"))
            } else {
                repository.deleteChat(chatId)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}