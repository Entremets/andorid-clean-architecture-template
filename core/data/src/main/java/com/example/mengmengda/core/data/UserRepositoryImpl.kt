package com.example.mengmengda.core.data

import com.example.mengmengda.core.domain.UserRepository
import com.example.mengmengda.core.model.User
import com.example.mengmengda.core.network.api.UserApi
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val userApi: UserApi,
) : UserRepository {
    override suspend fun getUser(id: Int): User {
        val networkUser = userApi.getUser(id)
        return User(
            id = networkUser.id,
            name = networkUser.name,
        )
    }
}
