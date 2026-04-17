package com.kotfow.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kotfow.domain.usecase.LoginUseCase
import com.kotfow.utils.ErrorMapper
import com.kotfow.utils.UiState
import com.kotfow.utils.Validators
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface LoginNavEvent {
    data class ToOtp(val otpSessionId: String) : LoginNavEvent
}

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val uiState: StateFlow<UiState<Unit>> = _uiState.asStateFlow()

    private val _navEvents = MutableSharedFlow<LoginNavEvent>(extraBufferCapacity = 1)
    val navEvents: SharedFlow<LoginNavEvent> = _navEvents.asSharedFlow()

    fun submit(identifier: String) {
        val trimmed = identifier.trim()
        val isValid = Validators.isValidEmail(trimmed) || Validators.isValidPhone(trimmed)
        if (!isValid) {
            _uiState.value = UiState.Error(
                message = "Enter a valid email or mobile number.",
                canRetry = false,
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = UiState.Loading
            runCatching { loginUseCase(trimmed) }
                .onSuccess { session ->
                    _uiState.value = UiState.Idle
                    _navEvents.tryEmit(LoginNavEvent.ToOtp(session.sessionId))
                }
                .onFailure { t ->
                    val (message, canRetry) = ErrorMapper.toMessage(t)
                    _uiState.value = UiState.Error(message = message, cause = t, canRetry = canRetry)
                }
        }
    }

    fun resetError() {
        if (_uiState.value is UiState.Error) _uiState.value = UiState.Idle
    }
}
