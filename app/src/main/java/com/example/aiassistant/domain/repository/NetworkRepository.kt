package com.example.aiassistant.domain.repository

interface NetworkRepository {

    suspend fun isNetworkAvailable(): Boolean
}