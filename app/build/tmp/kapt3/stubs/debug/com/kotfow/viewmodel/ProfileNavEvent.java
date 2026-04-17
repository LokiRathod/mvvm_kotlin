package com.kotfow.viewmodel;

import androidx.lifecycle.ViewModel;
import com.kotfow.domain.model.Profile;
import com.kotfow.domain.usecase.LogoutUseCase;
import com.kotfow.domain.usecase.ObserveProfileUseCase;
import com.kotfow.utils.UiState;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003\u00a8\u0006\u0004\u00c0\u0006\u0003"}, d2 = {"Lcom/kotfow/viewmodel/ProfileNavEvent;", "", "ToLogin", "Lcom/kotfow/viewmodel/ProfileNavEvent$ToLogin;", "app_debug"})
public abstract interface ProfileNavEvent {
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0003J\t\u0010\b\u001a\u00020\tH\u00d6\u0001J\t\u0010\n\u001a\u00020\u000bH\u00d6\u0001\u00a8\u0006\f"}, d2 = {"Lcom/kotfow/viewmodel/ProfileNavEvent$ToLogin;", "Lcom/kotfow/viewmodel/ProfileNavEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class ToLogin implements com.kotfow.viewmodel.ProfileNavEvent {
        @org.jetbrains.annotations.NotNull()
        public static final com.kotfow.viewmodel.ProfileNavEvent.ToLogin INSTANCE = null;
        
        private ToLogin() {
            super();
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}