package com.example.aiassistant.data.database.dbo

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.aiassistant.data.database.converter.DateConverter
import com.example.aiassistant.domain.models.MessageRole
import com.example.aiassistant.domain.models.MessageStatus
import com.example.aiassistant.domain.models.MessageType
import java.util.Date

@Entity(
    tableName = "messages",
    foreignKeys = [
        ForeignKey(
            entity = ChatDbo::class,
            parentColumns = ["id"],
            childColumns = ["chatId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("chatId")]
)
@TypeConverters(DateConverter::class)
data class MessageDbo(
    @PrimaryKey
    val id: String,
    val chatId: String,
    val content: String,
    val role: MessageRole,
    val type: MessageType = MessageType.TEXT,
    val imageUrl: String? = null,
    val createdAt: Date,
    val status: MessageStatus,
    val tokensUsed: Int? = null
)