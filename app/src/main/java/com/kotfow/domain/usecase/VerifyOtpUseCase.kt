package com.kotfow.domain.usecase

import com.kotfow.domain.model.AuthResult
import com.kotfow.domain.repository.AuthRepository
import javax.inject.Inject

class VerifyOtpUseCase @Inject constructor(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(sessionId: String, otp: String): AuthResult {
        return authRepository.verifyOtp(sessionId, otp)
    }
}
