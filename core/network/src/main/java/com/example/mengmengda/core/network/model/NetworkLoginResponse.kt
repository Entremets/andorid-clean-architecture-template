package com.example.mengmengda.core.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NetworkLoginResponse(
    @SerialName("token") val token: String,
)
