package com.example.aiassistant.domain.models

import java.util.Date

data class Message(
    val id: String,
    val chatId: String,
    val content: String,
    val role: MessageRole,
    val type: MessageType = MessageType.TEXT,
    val imageUrl: String? = null,
    val createdAt: Date,
    val status: MessageStatus
)

enum class MessageRole {
    USER,
    ASSISTANT
}

enum class MessageStatus {
    SENDING,
    SENT,
    ERROR
}

enum class MessageType {
    TEXT,
    IMAGE
}