package com.example.aiassistant.domain.usecases.chat

import com.example.aiassistant.domain.models.Message
import com.example.aiassistant.domain.repository.ChatRepository
import kotlinx.coroutines.flow.Flow

class GetMessagesUseCase(
    private val repository: ChatRepository
) {
    operator fun invoke(chatId: String): Flow<List<Message>> = repository.getMessages(chatId)
}