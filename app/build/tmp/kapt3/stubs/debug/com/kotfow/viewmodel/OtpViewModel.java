package com.kotfow.viewmodel;

import androidx.lifecycle.ViewModel;
import com.kotfow.domain.usecase.VerifyOtpUseCase;
import com.kotfow.utils.ErrorMapper;
import com.kotfow.utils.UiState;
import com.kotfow.utils.Validators;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017J\u0006\u0010\u0019\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\u001a"}, d2 = {"Lcom/kotfow/viewmodel/OtpViewModel;", "Landroidx/lifecycle/ViewModel;", "verifyOtpUseCase", "Lcom/kotfow/domain/usecase/VerifyOtpUseCase;", "<init>", "(Lcom/kotfow/domain/usecase/VerifyOtpUseCase;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/kotfow/utils/UiState;", "", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_navEvents", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/kotfow/viewmodel/OtpNavEvent;", "navEvents", "Lkotlinx/coroutines/flow/SharedFlow;", "getNavEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "verify", "sessionId", "", "otp", "resetError", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class OtpViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.kotfow.domain.usecase.VerifyOtpUseCase verifyOtpUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.kotfow.utils.UiState<kotlin.Unit>> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.kotfow.utils.UiState<kotlin.Unit>> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableSharedFlow<com.kotfow.viewmodel.OtpNavEvent> _navEvents = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.SharedFlow<com.kotfow.viewmodel.OtpNavEvent> navEvents = null;
    
    @javax.inject.Inject()
    public OtpViewModel(@org.jetbrains.annotations.NotNull()
    com.kotfow.domain.usecase.VerifyOtpUseCase verifyOtpUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.kotfow.utils.UiState<kotlin.Unit>> getUiState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.SharedFlow<com.kotfow.viewmodel.OtpNavEvent> getNavEvents() {
        return null;
    }
    
    public final void verify(@org.jetbrains.annotations.NotNull()
    java.lang.String sessionId, @org.jetbrains.annotations.NotNull()
    java.lang.String otp) {
    }
    
    public final void resetError() {
    }
}