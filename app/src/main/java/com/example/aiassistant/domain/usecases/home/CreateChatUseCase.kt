package com.example.aiassistant.domain.usecases.home

import com.example.aiassistant.domain.models.Chat
import com.example.aiassistant.domain.repository.HomeRepository

class CreateChatUseCase(
    private val repository: HomeRepository
) {
    suspend operator fun invoke(title: String): Result<Chat> {
        if (title.isBlank()) {
            return Result.failure(IllegalArgumentException("Title cannot be empty"))
        }
        return repository.createChat(title)
    }
}