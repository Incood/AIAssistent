package com.example.aiassistant.data.repository

import com.example.aiassistant.BuildConfig
import com.example.aiassistant.data.api.AuthApi
import com.example.aiassistant.data.datasource.TokenDataSource
import com.example.aiassistant.data.models.response.TokenResponse
import com.example.aiassistant.domain.repository.TokenRepository
import kotlinx.coroutines.sync.withLock
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TokenRepositoryImpl @Inject constructor(
    private val tokenDataSource: TokenDataSource,
    private val authApi: AuthApi
) : TokenRepository {

    private val authorizationKey = BuildConfig.MY_API_KEY

    private val mutex = kotlinx.coroutines.sync.Mutex()

    override suspend fun getValidToken(): String {
        return mutex.withLock {

            if (tokenDataSource.isTokenValid()) {
                return tokenDataSource.getAccessToken()
                    ?: throw IllegalStateException("Token is null")
            }

            val newToken = fetchNewToken()
            tokenDataSource.saveToken(newToken)

            newToken.accessToken
        }
    }

    override suspend fun refreshToken(): String {
        return mutex.withLock {
            val newToken = fetchNewToken()
            tokenDataSource.saveToken(newToken)
            newToken.accessToken
        }
    }

    private suspend fun fetchNewToken(): TokenResponse {
        val response = authApi.getAccessToken(
            authorization = "Basic $authorizationKey",
            requestId = UUID.randomUUID().toString()
        )

        if (!response.isSuccessful) {
            throw Exception("Token error: ${response.code()}")
        }

        return response.body()!!
    }
}