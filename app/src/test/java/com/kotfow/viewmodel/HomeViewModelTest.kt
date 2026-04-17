package com.kotfow.viewmodel

import com.kotfow.MainDispatcherRule
import com.kotfow.domain.model.User
import com.kotfow.domain.usecase.GetUsersUseCase
import com.kotfow.utils.UiState
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {
    private val dispatcher = StandardTestDispatcher()

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule(dispatcher)

    @Test
    fun `refresh emits success when use case succeeds`() = runTest(dispatcher) {
        val useCase = mockk<GetUsersUseCase>()
        coEvery { useCase.invoke() } returns listOf(
            User(id = "1", name = "Ada", email = "ada@x.com", avatarUrl = "url"),
        )

        val vm = HomeViewModel(getUsersUseCase = useCase)
        advanceUntilIdle()

        assertTrue(vm.uiState.value is UiState.Success)
    }
}
