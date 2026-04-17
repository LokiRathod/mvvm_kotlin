package com.kotfow.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kotfow.domain.model.Profile
import com.kotfow.domain.usecase.LogoutUseCase
import com.kotfow.domain.usecase.ObserveProfileUseCase
import com.kotfow.utils.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface ProfileNavEvent {
    data object ToLogin : ProfileNavEvent
}

@HiltViewModel
class ProfileViewModel @Inject constructor(
    observeProfileUseCase: ObserveProfileUseCase,
    private val logoutUseCase: LogoutUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow<UiState<Profile>>(UiState.Loading)
    val uiState: StateFlow<UiState<Profile>> = _uiState.asStateFlow()

    private val _navEvents = MutableSharedFlow<ProfileNavEvent>(extraBufferCapacity = 1)
    val navEvents: SharedFlow<ProfileNavEvent> = _navEvents.asSharedFlow()

    private val _isLoggingOut = MutableStateFlow(false)
    val isLoggingOut: StateFlow<Boolean> = _isLoggingOut.asStateFlow()

    init {
        viewModelScope.launch {
            observeProfileUseCase().collect { profile ->
                _uiState.value = if (profile == null) {
                    UiState.Error(
                        message = "No cached profile found. Please login again.",
                        canRetry = false,
                    )
                } else {
                    UiState.Success(profile)
                }
            }
        }
    }

    fun logout() {
        if (_isLoggingOut.value) return

        viewModelScope.launch {
            _isLoggingOut.value = true
            runCatching { logoutUseCase() }
                .onSuccess {
                    _navEvents.tryEmit(ProfileNavEvent.ToLogin)
                }
                .onFailure { t ->
                    _uiState.value = UiState.Error(
                        message = t.message ?: "Logout failed.",
                        cause = t,
                        canRetry = true,
                    )
                }
            _isLoggingOut.value = false
        }
    }
}
