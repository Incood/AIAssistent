package com.example.aiassistant.domain.models

import java.util.Date
import java.util.UUID

data class Chat(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val previewText: String,
    val createdAt: Date,
    val updatedAt: Date,
    val unreadCount: Int = 0
)