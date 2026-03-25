package com.example.aiassistant.domain.repository

interface TokenRepository {
    suspend fun getValidToken(): String
    suspend fun refreshToken(): String
}