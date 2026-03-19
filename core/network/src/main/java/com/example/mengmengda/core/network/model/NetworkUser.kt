package com.example.mengmengda.core.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NetworkUser(
    @SerialName("id") val id: Int,
    @SerialName("name") val name: String,
)
