package com.example.aiassistant.data.mapper

import com.example.aiassistant.data.database.dbo.MessageDbo
import com.example.aiassistant.domain.models.Message

fun MessageDbo.toDomain(): Message = Message(
    id = id,
    chatId = chatId,
    content = content,
    role = role,
    type = type,
    imageUrl = imageUrl,
    createdAt = createdAt,
    status = status
)

fun Message.toEntity(): MessageDbo = MessageDbo(
    id = id,
    chatId = chatId,
    content = content,
    role = role,
    type = type,
    imageUrl = imageUrl,
    createdAt = createdAt,
    status = status,
    tokensUsed = null
)