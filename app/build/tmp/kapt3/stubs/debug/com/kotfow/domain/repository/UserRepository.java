package com.kotfow.domain.repository;

import com.kotfow.domain.model.Profile;
import com.kotfow.domain.model.User;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H&\u00a8\u0006\t\u00c0\u0006\u0003"}, d2 = {"Lcom/kotfow/domain/repository/UserRepository;", "", "getUsersNetworkFirst", "", "Lcom/kotfow/domain/model/User;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeCachedProfile", "Lkotlinx/coroutines/flow/Flow;", "Lcom/kotfow/domain/model/Profile;", "app_debug"})
public abstract interface UserRepository {
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUsersNetworkFirst(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.kotfow.domain.model.User>> $completion);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.kotfow.domain.model.Profile> observeCachedProfile();
}