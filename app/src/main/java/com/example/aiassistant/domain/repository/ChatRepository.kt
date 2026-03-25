package com.example.aiassistant.domain.repository

import com.example.aiassistant.domain.models.Chat
import com.example.aiassistant.domain.models.Message
import com.example.aiassistant.domain.models.MessageRole
import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    fun getMessages(chatId: String): Flow<List<Message>>
    suspend fun getChatById(chatId: String): Chat?
    suspend fun sendMessage(chatId: String, content: String, role: MessageRole): Message
    suspend fun deleteAllMessages(chatId: String)
}