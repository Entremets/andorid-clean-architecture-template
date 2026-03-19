package com.example.mengmengda.core.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NetworkLoginRequest(
    @SerialName("email") val email: String,
    @SerialName("password") val password: String,
)
