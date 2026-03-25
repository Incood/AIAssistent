package com.example.aiassistant.data.repository

import android.content.Context
import com.example.aiassistant.data.api.ChatApi
import com.example.aiassistant.data.database.dao.ChatDao
import com.example.aiassistant.data.database.dao.MessageDao
import com.example.aiassistant.data.database.dbo.MessageDbo
import com.example.aiassistant.data.mapper.toApiRole
import com.example.aiassistant.data.mapper.toDomain
import com.example.aiassistant.data.models.request.ChatRequest
import com.example.aiassistant.data.models.request.GigaMessage
import com.example.aiassistant.domain.models.Chat
import com.example.aiassistant.domain.models.Message
import com.example.aiassistant.domain.models.MessageRole
import com.example.aiassistant.domain.models.MessageStatus
import com.example.aiassistant.domain.models.MessageType
import com.example.aiassistant.domain.repository.ChatRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.io.File
import java.util.Date
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChatRepositoryImpl @Inject constructor(
    private val messageDao: MessageDao,
    private val chatDao: ChatDao,
    private val chatApi: ChatApi,
    @ApplicationContext private val context: Context
) : ChatRepository {

    override fun getMessages(chatId: String): Flow<List<Message>> {
        return messageDao.getMessagesByChatId(chatId)
            .map { messages -> messages.map { it.toDomain() } }
    }

    override suspend fun getChatById(chatId: String): Chat? {
        return chatDao.getChatById(chatId)?.toDomain()
    }

    override suspend fun sendMessage(
        chatId: String,
        content: String,
        role: MessageRole
    ): Message {

        val now = Date()
        val userMessage = MessageDbo(
            id = UUID.randomUUID().toString(),
            chatId = chatId,
            content = content,
            role = role,
            createdAt = now,
            status = MessageStatus.SENT
        )
        messageDao.insertMessage(userMessage)

        val aiMessageId = UUID.randomUUID().toString()
        val aiMessage = MessageDbo(
            id = aiMessageId,
            chatId = chatId,
            content = "",
            role = MessageRole.ASSISTANT,
            createdAt = Date(),
            status = MessageStatus.SENDING
        )
        messageDao.insertMessage(aiMessage)

        return try {
            val history = messageDao.getMessagesList(chatId)
                .filter {
                    it.content.isNotBlank() &&
                            it.status == MessageStatus.SENT &&
                            !it.content.contains("timeout", ignoreCase = true)
                }
                .map {
                    GigaMessage(
                        role = it.role.toApiRole(),
                        content = it.content
                    )
                }

            val response = chatApi.sendMessage(
                ChatRequest(
                    model = "GigaChat",
                    messages = listOf(
                        GigaMessage(
                            role = "system",
                            content = "Ты полезный AI ассистент"
                        )
                    ) + history,
                    function_call = "auto"
                )
            )

            val aiText = response.body()
                ?.choices
                ?.firstOrNull()
                ?.message
                ?.content
                ?: throw Exception("Empty response")

            val imageId = Regex("""src="([^"]+)"""")
                .find(aiText)
                ?.groupValues
                ?.get(1)

            if (imageId != null) {

                val imageResponse = chatApi.downloadImage(imageId)

                val bytes = imageResponse.body()?.bytes()
                    ?: throw Exception("Image download failed")

                val file = File(context.cacheDir, "$imageId.jpg")
                file.writeBytes(bytes)

                val cleanText = aiText.replace(Regex("<img.*?>"), "").trim()

                val updated = aiMessage.copy(
                    content = cleanText,
                    type = MessageType.IMAGE,
                    imageUrl = file.absolutePath,
                    status = MessageStatus.SENT
                )

                messageDao.updateMessage(updated)
                return updated.toDomain()
            }

            val updated = aiMessage.copy(
                content = aiText,
                status = MessageStatus.SENT
            )

            messageDao.updateMessage(updated)
            chatDao.updatePreview(chatId, aiText.take(50), Date())

            updated.toDomain()

        } catch (e: Exception) {
            val error = aiMessage.copy(
                status = MessageStatus.ERROR,
                content = e.message ?: "Error"
            )
            messageDao.updateMessage(error)
            throw e
        }
    }

    override suspend fun deleteAllMessages(chatId: String) {
        messageDao.deleteMessagesByChatId(chatId)
    }
}