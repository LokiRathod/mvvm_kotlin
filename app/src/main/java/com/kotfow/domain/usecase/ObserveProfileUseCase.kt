package com.kotfow.domain.usecase

import com.kotfow.domain.model.Profile
import com.kotfow.domain.repository.UserRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class ObserveProfileUseCase @Inject constructor(
    private val userRepository: UserRepository,
) {
    operator fun invoke(): Flow<Profile?> {
        return userRepository.observeCachedProfile()
    }
}
