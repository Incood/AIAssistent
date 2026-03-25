package com.example.aiassistant.data.mapper

import com.example.aiassistant.domain.models.MessageRole

fun MessageRole.toApiRole(): String {
    return when (this) {
        MessageRole.USER -> "user"
        MessageRole.ASSISTANT -> "assistant"
    }
}