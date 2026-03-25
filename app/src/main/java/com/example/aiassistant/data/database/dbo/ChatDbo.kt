package com.example.aiassistant.data.database.dbo

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.aiassistant.data.database.converter.DateConverter
import java.util.Date

@Entity(tableName = "chats")
@TypeConverters(DateConverter::class)
data class ChatDbo(
    @PrimaryKey
    val id: String,
    val title: String,
    val previewText: String,
    val createdAt: Date,
    val updatedAt: Date,
    val unreadCount: Int = 0
)