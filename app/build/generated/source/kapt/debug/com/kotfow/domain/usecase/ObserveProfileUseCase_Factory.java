package com.kotfow.domain.usecase;

import com.kotfow.domain.repository.UserRepository;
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
public final class ObserveProfileUseCase_Factory implements Factory<ObserveProfileUseCase> {
  private final Provider<UserRepository> userRepositoryProvider;

  private ObserveProfileUseCase_Factory(Provider<UserRepository> userRepositoryProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public ObserveProfileUseCase get() {
    return newInstance(userRepositoryProvider.get());
  }

  public static ObserveProfileUseCase_Factory create(
      Provider<UserRepository> userRepositoryProvider) {
    return new ObserveProfileUseCase_Factory(userRepositoryProvider);
  }

  public static ObserveProfileUseCase newInstance(UserRepository userRepository) {
    return new ObserveProfileUseCase(userRepository);
  }
}
