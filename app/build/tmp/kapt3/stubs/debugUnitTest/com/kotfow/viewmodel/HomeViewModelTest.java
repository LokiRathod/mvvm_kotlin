package com.kotfow.viewmodel;

import com.kotfow.MainDispatcherRule;
import com.kotfow.domain.model.User;
import com.kotfow.domain.usecase.GetUsersUseCase;
import com.kotfow.utils.UiState;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import org.junit.Rule;
import org.junit.Test;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\n\u001a\u00060\u000bj\u0002`\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u00020\u00078\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\r"}, d2 = {"Lcom/kotfow/viewmodel/HomeViewModelTest;", "", "<init>", "()V", "dispatcher", "Lkotlinx/coroutines/test/TestDispatcher;", "mainDispatcherRule", "Lcom/kotfow/MainDispatcherRule;", "getMainDispatcherRule", "()Lcom/kotfow/MainDispatcherRule;", "refresh emits success when use case succeeds", "", "Lkotlinx/coroutines/test/TestResult;", "app_debugUnitTest"})
@kotlin.OptIn(markerClass = {kotlinx.coroutines.ExperimentalCoroutinesApi.class})
public final class HomeViewModelTest {
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.test.TestDispatcher dispatcher = null;
    @org.jetbrains.annotations.NotNull()
    private final com.kotfow.MainDispatcherRule mainDispatcherRule = null;
    
    public HomeViewModelTest() {
        super();
    }
    
    @org.junit.Rule()
    @org.jetbrains.annotations.NotNull()
    public final com.kotfow.MainDispatcherRule getMainDispatcherRule() {
        return null;
    }
}