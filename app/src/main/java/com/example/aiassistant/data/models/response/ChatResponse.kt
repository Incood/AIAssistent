package com.example.aiassistant.data.models.response

import com.example.aiassistant.data.models.request.GigaMessage

data class ChatResponse(
    val choices: List<Choice>
)

data class Choice(
    val message: GigaMessage
)