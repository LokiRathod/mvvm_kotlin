package com.kotfow.ui;

import androidx.compose.runtime.Composable;
import androidx.navigation.NavType;
import com.kotfow.viewmodel.LoginNavEvent;
import com.kotfow.viewmodel.LoginViewModel;
import com.kotfow.viewmodel.OtpNavEvent;
import com.kotfow.viewmodel.OtpViewModel;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/kotfow/ui/Routes;", "", "<init>", "()V", "Login", "", "Otp", "Home", "Profile", "otp", "sessionId", "app_debug"})
public final class Routes {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String Login = "login";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String Otp = "otp/{sessionId}";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String Home = "home";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String Profile = "profile";
    @org.jetbrains.annotations.NotNull()
    public static final com.kotfow.ui.Routes INSTANCE = null;
    
    private Routes() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String otp(@org.jetbrains.annotations.NotNull()
    java.lang.String sessionId) {
        return null;
    }
}