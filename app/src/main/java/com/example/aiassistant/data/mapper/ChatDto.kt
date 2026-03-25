package com.example.aiassistant.data.mapper

import com.example.aiassistant.data.database.dbo.ChatDbo
import com.example.aiassistant.domain.models.Chat
import java.util.Date

fun ChatDbo.toDomain(): Chat = Chat(
    id = id,
    title = title,
    previewText = previewText,
    createdAt = createdAt,
    updatedAt = updatedAt,
    unreadCount = unreadCount
)

fun Chat.toEntity(): ChatDbo = ChatDbo(
    id = id,
    title = title,
    previewText = previewText,
    createdAt = createdAt,
    updatedAt = updatedAt,
    unreadCount = unreadCount
)