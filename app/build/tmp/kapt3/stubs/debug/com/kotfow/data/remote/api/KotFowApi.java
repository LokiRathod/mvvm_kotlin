package com.kotfow.data.remote.api;

import com.kotfow.data.remote.model.GetUsersResponse;
import com.kotfow.data.remote.model.LoginRequest;
import com.kotfow.data.remote.model.LoginResponse;
import com.kotfow.data.remote.model.VerifyOtpRequest;
import com.kotfow.data.remote.model.VerifyOtpResponse;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\u0004\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\r\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u000f\u00a8\u0006\u0010\u00c0\u0006\u0003"}, d2 = {"Lcom/kotfow/data/remote/api/KotFowApi;", "", "login", "Lcom/kotfow/data/remote/model/LoginResponse;", "request", "Lcom/kotfow/data/remote/model/LoginRequest;", "(Lcom/kotfow/data/remote/model/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyOtp", "Lcom/kotfow/data/remote/model/VerifyOtpResponse;", "Lcom/kotfow/data/remote/model/VerifyOtpRequest;", "(Lcom/kotfow/data/remote/model/VerifyOtpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUsers", "Lcom/kotfow/data/remote/model/GetUsersResponse;", "bearerToken", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface KotFowApi {
    
    @retrofit2.http.POST(value = "login")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object login(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.kotfow.data.remote.model.LoginRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.kotfow.data.remote.model.LoginResponse> $completion);
    
    @retrofit2.http.POST(value = "verifyOtp")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object verifyOtp(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.kotfow.data.remote.model.VerifyOtpRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.kotfow.data.remote.model.VerifyOtpResponse> $completion);
    
    @retrofit2.http.GET(value = "users")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUsers(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String bearerToken, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.kotfow.data.remote.model.GetUsersResponse> $completion);
}