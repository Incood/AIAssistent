package com.example.aiassistant.data.models.response

import com.squareup.moshi.Json

data class TokenResponse(
    @Json(name = "access_token")
    val accessToken: String,
    @Json(name = "expires_at")
    val expiresAt: Long
)