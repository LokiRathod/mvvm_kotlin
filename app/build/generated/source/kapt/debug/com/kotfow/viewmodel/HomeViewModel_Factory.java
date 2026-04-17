package com.kotfow.viewmodel;

import com.kotfow.domain.usecase.GetUsersUseCase;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<GetUsersUseCase> getUsersUseCaseProvider;

  private HomeViewModel_Factory(Provider<GetUsersUseCase> getUsersUseCaseProvider) {
    this.getUsersUseCaseProvider = getUsersUseCaseProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(getUsersUseCaseProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<GetUsersUseCase> getUsersUseCaseProvider) {
    return new HomeViewModel_Factory(getUsersUseCaseProvider);
  }

  public static HomeViewModel newInstance(GetUsersUseCase getUsersUseCase) {
    return new HomeViewModel(getUsersUseCase);
  }
}
