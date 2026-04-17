package com.kotfow.viewmodel;

import com.kotfow.domain.usecase.VerifyOtpUseCase;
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
public final class OtpViewModel_Factory implements Factory<OtpViewModel> {
  private final Provider<VerifyOtpUseCase> verifyOtpUseCaseProvider;

  private OtpViewModel_Factory(Provider<VerifyOtpUseCase> verifyOtpUseCaseProvider) {
    this.verifyOtpUseCaseProvider = verifyOtpUseCaseProvider;
  }

  @Override
  public OtpViewModel get() {
    return newInstance(verifyOtpUseCaseProvider.get());
  }

  public static OtpViewModel_Factory create(Provider<VerifyOtpUseCase> verifyOtpUseCaseProvider) {
    return new OtpViewModel_Factory(verifyOtpUseCaseProvider);
  }

  public static OtpViewModel newInstance(VerifyOtpUseCase verifyOtpUseCase) {
    return new OtpViewModel(verifyOtpUseCase);
  }
}
