package com.example.mengmengda.core.domain

import com.example.mengmengda.core.model.User

interface UserRepository {
    suspend fun getUser(id: Int): User
}
