package com.example.mengmengda.core.data

import com.example.mengmengda.core.domain.AuthRepository
import com.example.mengmengda.core.model.AuthToken
import com.example.mengmengda.core.network.api.AuthApi
import com.example.mengmengda.core.network.model.NetworkLoginRequest
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val authApi: AuthApi,
) : AuthRepository {
    override suspend fun login(email: String, password: String): AuthToken {
        val res = authApi.login(NetworkLoginRequest(email = email, password = password))
        return AuthToken(token = res.token)
    }
}
