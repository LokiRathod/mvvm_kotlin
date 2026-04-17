package com.kotfow.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kotfow.domain.model.User
import com.kotfow.domain.usecase.GetUsersUseCase
import com.kotfow.utils.ErrorMapper
import com.kotfow.utils.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow<UiState<List<User>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<User>>> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            runCatching { getUsersUseCase() }
                .onSuccess { users -> _uiState.value = UiState.Success(users) }
                .onFailure { t ->
                    val (message, canRetry) = ErrorMapper.toMessage(t)
                    _uiState.value = UiState.Error(message = message, cause = t, canRetry = canRetry)
                }
        }
    }
}
