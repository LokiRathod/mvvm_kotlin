package com.kotfow.domain.usecase

import com.kotfow.domain.model.OtpSession
import com.kotfow.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(identifier: String): OtpSession {
        return authRepository.requestOtp(identifier)
    }
}
