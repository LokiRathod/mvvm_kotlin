package com.kotfow.data.repository;

import com.kotfow.data.local.SessionDataStore;
import com.kotfow.data.remote.api.KotFowApi;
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
public final class AuthRepositoryImpl_Factory implements Factory<AuthRepositoryImpl> {
  private final Provider<KotFowApi> apiProvider;

  private final Provider<SessionDataStore> sessionDataStoreProvider;

  private AuthRepositoryImpl_Factory(Provider<KotFowApi> apiProvider,
      Provider<SessionDataStore> sessionDataStoreProvider) {
    this.apiProvider = apiProvider;
    this.sessionDataStoreProvider = sessionDataStoreProvider;
  }

  @Override
  public AuthRepositoryImpl get() {
    return newInstance(apiProvider.get(), sessionDataStoreProvider.get());
  }

  public static AuthRepositoryImpl_Factory create(Provider<KotFowApi> apiProvider,
      Provider<SessionDataStore> sessionDataStoreProvider) {
    return new AuthRepositoryImpl_Factory(apiProvider, sessionDataStoreProvider);
  }

  public static AuthRepositoryImpl newInstance(KotFowApi api, SessionDataStore sessionDataStore) {
    return new AuthRepositoryImpl(api, sessionDataStore);
  }
}
