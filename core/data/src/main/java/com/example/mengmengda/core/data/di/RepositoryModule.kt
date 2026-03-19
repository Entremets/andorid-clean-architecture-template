package com.example.mengmengda.core.data.di

import com.example.mengmengda.core.data.AuthRepositoryImpl
import com.example.mengmengda.core.data.UserRepositoryImpl
import com.example.mengmengda.core.domain.AuthRepository
import com.example.mengmengda.core.domain.UserRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindUserRepository(impl: UserRepositoryImpl): UserRepository

    @Binds
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository
}
