package com.kotfow.domain.usecase;

import com.kotfow.domain.model.AuthResult;
import com.kotfow.domain.repository.AuthRepository;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0086B\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/kotfow/domain/usecase/VerifyOtpUseCase;", "", "authRepository", "Lcom/kotfow/domain/repository/AuthRepository;", "<init>", "(Lcom/kotfow/domain/repository/AuthRepository;)V", "invoke", "Lcom/kotfow/domain/model/AuthResult;", "sessionId", "", "otp", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class VerifyOtpUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.kotfow.domain.repository.AuthRepository authRepository = null;
    
    @javax.inject.Inject()
    public VerifyOtpUseCase(@org.jetbrains.annotations.NotNull()
    com.kotfow.domain.repository.AuthRepository authRepository) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object invoke(@org.jetbrains.annotations.NotNull()
    java.lang.String sessionId, @org.jetbrains.annotations.NotNull()
    java.lang.String otp, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.kotfow.domain.model.AuthResult> $completion) {
        return null;
    }
}