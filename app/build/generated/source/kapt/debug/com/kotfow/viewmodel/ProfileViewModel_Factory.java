package com.kotfow.viewmodel;

import com.kotfow.domain.usecase.LogoutUseCase;
import com.kotfow.domain.usecase.ObserveProfileUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<ObserveProfileUseCase> observeProfileUseCaseProvider;

  private final Provider<LogoutUseCase> logoutUseCaseProvider;

  private ProfileViewModel_Factory(Provider<ObserveProfileUseCase> observeProfileUseCaseProvider,
      Provider<LogoutUseCase> logoutUseCaseProvider) {
    this.observeProfileUseCaseProvider = observeProfileUseCaseProvider;
    this.logoutUseCaseProvider = logoutUseCaseProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(observeProfileUseCaseProvider.get(), logoutUseCaseProvider.get());
  }

  public static ProfileViewModel_Factory create(
      Provider<ObserveProfileUseCase> observeProfileUseCaseProvider,
      Provider<LogoutUseCase> logoutUseCaseProvider) {
    return new ProfileViewModel_Factory(observeProfileUseCaseProvider, logoutUseCaseProvider);
  }

  public static ProfileViewModel newInstance(ObserveProfileUseCase observeProfileUseCase,
      LogoutUseCase logoutUseCase) {
    return new ProfileViewModel(observeProfileUseCase, logoutUseCase);
  }
}
