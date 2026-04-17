package com.kotfow.domain.usecase

import com.kotfow.domain.model.AuthResult
import com.kotfow.domain.model.OtpSession
import com.kotfow.domain.repository.AuthRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class LoginUseCaseTest {
    @Test
    fun `returns otp session from repository`() = runTest {
        val repo = object : AuthRepository {
            override suspend fun requestOtp(identifier: String): OtpSession {
                return OtpSession(sessionId = "session_123")
            }

            override suspend fun verifyOtp(sessionId: String, otp: String): AuthResult {
                error("not needed")
            }

            override suspend fun getToken(): String? = null
        }

        val useCase = LoginUseCase(authRepository = repo)
        val result = useCase("a@b.com")

        assertEquals("session_123", result.sessionId)
    }
}
