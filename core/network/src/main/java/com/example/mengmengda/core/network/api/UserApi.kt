package com.example.mengmengda.core.network.api

import com.example.mengmengda.core.network.model.NetworkUser
import retrofit2.http.GET
import retrofit2.http.Path

interface UserApi {
    @GET("users/{id}")
    suspend fun getUser(@Path("id") id: Int): NetworkUser
}
