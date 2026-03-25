package com.example.aiassistant.data.api

import com.example.aiassistant.data.models.request.ChatRequest
import com.example.aiassistant.data.models.response.ChatResponse
import com.example.aiassistant.data.models.response.TokenResponse
import retrofit2.Response
import retrofit2.http.*

interface ChatApi {

    @POST("api/v1/chat/completions")
    suspend fun sendMessage(
        @Body request: ChatRequest
    ): Response<ChatResponse>
}