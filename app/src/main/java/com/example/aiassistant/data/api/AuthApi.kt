package com.example.aiassistant.data.api

import com.example.aiassistant.data.models.response.TokenResponse
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.Header
import retrofit2.http.POST

interface AuthApi {

    @FormUrlEncoded
    @POST("api/v2/oauth")
    suspend fun getAccessToken(
        @Header("Authorization") authorization: String,
        @Header("RQUID") requestId: String,
        @Field("scope") scope: String = "GIGACHAT_API_PERS"
    ): Response<TokenResponse>
}