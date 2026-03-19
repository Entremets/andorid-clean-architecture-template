package com.example.mengmengda.core.domain

import com.example.mengmengda.core.model.AuthToken

interface AuthRepository {
    suspend fun login(email: String, password: String): AuthToken
}
