package com.example.aiassistant.domain.usecases.chat

import com.example.aiassistant.domain.repository.ChatRepository

class DeleteAllMessagesUseCase(
    private val repository: ChatRepository
) {
    suspend operator fun invoke(chatId: String) = repository.deleteAllMessages(chatId)
}