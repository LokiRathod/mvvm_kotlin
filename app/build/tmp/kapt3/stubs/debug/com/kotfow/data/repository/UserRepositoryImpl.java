package com.kotfow.data.repository;

import com.kotfow.data.local.SessionDataStore;
import com.kotfow.data.remote.api.KotFowApi;
import com.kotfow.domain.model.Profile;
import com.kotfow.domain.model.User;
import com.kotfow.domain.repository.UserRepository;
import javax.inject.Inject;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/kotfow/data/repository/UserRepositoryImpl;", "Lcom/kotfow/domain/repository/UserRepository;", "api", "Lcom/kotfow/data/remote/api/KotFowApi;", "sessionDataStore", "Lcom/kotfow/data/local/SessionDataStore;", "<init>", "(Lcom/kotfow/data/remote/api/KotFowApi;Lcom/kotfow/data/local/SessionDataStore;)V", "getUsersNetworkFirst", "", "Lcom/kotfow/domain/model/User;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeCachedProfile", "Lkotlinx/coroutines/flow/Flow;", "Lcom/kotfow/domain/model/Profile;", "app_debug"})
public final class UserRepositoryImpl implements com.kotfow.domain.repository.UserRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.kotfow.data.remote.api.KotFowApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.kotfow.data.local.SessionDataStore sessionDataStore = null;
    
    @javax.inject.Inject()
    public UserRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.kotfow.data.remote.api.KotFowApi api, @org.jetbrains.annotations.NotNull()
    com.kotfow.data.local.SessionDataStore sessionDataStore) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getUsersNetworkFirst(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.kotfow.domain.model.User>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.kotfow.domain.model.Profile> observeCachedProfile() {
        return null;
    }
}