package com.kotfow.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kotfow.domain.usecase.VerifyOtpUseCase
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

sealed interface OtpNavEvent {
    data object ToHome : OtpNavEvent
}

@HiltViewModel
class OtpViewModel @Inject constructor(
    private val verifyOtpUseCase: VerifyOtpUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val uiState: StateFlow<UiState<Unit>> = _uiState.asStateFlow()

    private val _navEvents = MutableSharedFlow<OtpNavEvent>(extraBufferCapacity = 1)
    val navEvents: SharedFlow<OtpNavEvent> = _navEvents.asSharedFlow()

    fun verify(sessionId: String, otp: String) {
        if (!Validators.isValidOtp(otp)) {
            _uiState.value = UiState.Error(
                message = "OTP must be 6 digits.",
                canRetry = false,
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = UiState.Loading
            runCatching { verifyOtpUseCase(sessionId, otp) }
                .onSuccess {
                    _uiState.value = UiState.Idle
                    _navEvents.tryEmit(OtpNavEvent.ToHome)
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
