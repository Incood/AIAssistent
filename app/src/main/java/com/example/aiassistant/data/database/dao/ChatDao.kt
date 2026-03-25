package com.example.aiassistant.data.database.dao

import androidx.paging.PagingSource
import androidx.room.*
import com.example.aiassistant.data.database.dbo.ChatDbo
import java.util.Date

@Dao
interface ChatDao {

    @Query("""
        SELECT * FROM chats 
        WHERE (:query == '' 
            OR title LIKE '%' || :query || '%' 
            OR previewText LIKE '%' || :query || '%')
        ORDER BY updatedAt DESC
    """)
    fun getChatsPaging(query: String): PagingSource<Int, ChatDbo>

    @Query("SELECT * FROM chats WHERE id = :chatId")
    suspend fun getChatById(chatId: String): ChatDbo?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChat(chat: ChatDbo)

    @Query("DELETE FROM chats WHERE id = :chatId")
    suspend fun deleteChatById(chatId: String)

    @Query("UPDATE chats SET previewText = :preview, updatedAt = :updatedAt WHERE id = :chatId")
    suspend fun updatePreview(chatId: String, preview: String, updatedAt: Date)
}