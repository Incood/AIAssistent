package com.example.aiassistant.data.api

import com.example.aiassistant.domain.repository.TokenRepository
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import javax.inject.Inject
import dagger.Lazy

class AuthInterceptor @Inject constructor(
    private val tokenRepository: Lazy<TokenRepository>
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): okhttp3.Response {
        val originalRequest = chain.request()

        if (originalRequest.url.encodedPath.contains("/oauth")) {
            return chain.proceed(originalRequest)
        }

        val token = runBlocking {
            tokenRepository.get().getValidToken()
        }

        val request = originalRequest.newBuilder()
            .addHeader("Authorization", "Bearer $token")
            .build()

        val response = chain.proceed(request)

        if (response.code == 401) {
            response.close()

            val newToken = runBlocking {
                tokenRepository.get().refreshToken()
            }

            val newRequest = originalRequest.newBuilder()
                .removeHeader("Authorization")
                .addHeader("Authorization", "Bearer $newToken")
                .build()

            return chain.proceed(newRequest)
        }

        return response
    }
}