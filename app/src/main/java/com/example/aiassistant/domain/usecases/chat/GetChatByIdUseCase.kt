package com.example.aiassistant.domain.usecases.chat

import com.example.aiassistant.domain.models.Chat
import com.example.aiassistant.domain.repository.ChatRepository

class GetChatByIdUseCase(
    private val repository: ChatRepository
) {
    suspend operator fun invoke(chatId: String): Chat? = repository.getChatById(chatId)
}