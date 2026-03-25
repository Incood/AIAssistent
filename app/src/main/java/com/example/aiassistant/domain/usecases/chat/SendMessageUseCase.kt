package com.example.aiassistant.domain.usecases.chat

import com.example.aiassistant.domain.models.Message
import com.example.aiassistant.domain.models.MessageRole
import com.example.aiassistant.domain.repository.ChatRepository

class SendMessageUseCase(
    private val repository: ChatRepository
) {
    suspend operator fun invoke(chatId: String, content: String, role: MessageRole): Message =
        repository.sendMessage(chatId, content, role)
}