package com.example.mengmengda.core.domain

import javax.inject.Inject

class GetUserUseCase @Inject constructor(
    private val userRepository: UserRepository,
) {
    suspend operator fun invoke(id: Int) = userRepository.getUser(id)
}
