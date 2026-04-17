package com.kotfow.domain.usecase;

import com.kotfow.domain.repository.AuthRepository;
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
public final class VerifyOtpUseCase_Factory implements Factory<VerifyOtpUseCase> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private VerifyOtpUseCase_Factory(Provider<AuthRepository> authRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public VerifyOtpUseCase get() {
    return newInstance(authRepositoryProvider.get());
  }

  public static VerifyOtpUseCase_Factory create(Provider<AuthRepository> authRepositoryProvider) {
    return new VerifyOtpUseCase_Factory(authRepositoryProvider);
  }

  public static VerifyOtpUseCase newInstance(AuthRepository authRepository) {
    return new VerifyOtpUseCase(authRepository);
  }
}
