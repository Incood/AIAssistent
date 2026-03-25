package com.example.aiassistant.data.api

import com.example.aiassistant.data.models.request.ChatRequest
import com.example.aiassistant.data.models.response.ChatResponse
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.*

interface ChatApi {

    @POST("chat/completions")
    suspend fun sendMessage(
        @Body request: ChatRequest
    ): Response<ChatResponse>

    @GET("files/{id}/content")
    suspend fun downloadImage(
        @Path("id") id: String
    ): Response<ResponseBody>
}