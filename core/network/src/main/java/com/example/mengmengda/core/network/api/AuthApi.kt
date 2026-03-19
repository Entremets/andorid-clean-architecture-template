package com.example.mengmengda.core.network.api

import com.example.mengmengda.core.network.model.NetworkLoginRequest
import com.example.mengmengda.core.network.model.NetworkLoginResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {
    @POST("api/login")
    suspend fun login(@Body body: NetworkLoginRequest): NetworkLoginResponse
}
