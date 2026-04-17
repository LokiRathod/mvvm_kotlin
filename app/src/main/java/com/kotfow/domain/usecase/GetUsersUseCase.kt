package com.kotfow.domain.usecase

import com.kotfow.domain.model.User
import com.kotfow.domain.repository.UserRepository
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val userRepository: UserRepository,
) {
    suspend operator fun invoke(): List<User> {
        return userRepository.getUsersNetworkFirst()
    }
}
