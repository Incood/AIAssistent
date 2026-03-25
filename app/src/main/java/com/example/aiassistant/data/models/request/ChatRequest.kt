package com.example.aiassistant.data.models.request

data class ChatRequest(
    val model: String = "GigaChat",
    val messages: List<GigaMessage>,
    val stream: Boolean = false,
    val function_call: String
)

data class GigaMessage(
    val role: String,
    val content: String
)