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
public final class UserRepositoryImpl_Factory implements Factory<UserRepositoryImpl> {
  private final Provider<KotFowApi> apiProvider;

  private final Provider<SessionDataStore> sessionDataStoreProvider;

  private UserRepositoryImpl_Factory(Provider<KotFowApi> apiProvider,
      Provider<SessionDataStore> sessionDataStoreProvider) {
    this.apiProvider = apiProvider;
    this.sessionDataStoreProvider = sessionDataStoreProvider;
  }

  @Override
  public UserRepositoryImpl get() {
    return newInstance(apiProvider.get(), sessionDataStoreProvider.get());
  }

  public static UserRepositoryImpl_Factory create(Provider<KotFowApi> apiProvider,
      Provider<SessionDataStore> sessionDataStoreProvider) {
    return new UserRepositoryImpl_Factory(apiProvider, sessionDataStoreProvider);
  }

  public static UserRepositoryImpl newInstance(KotFowApi api, SessionDataStore sessionDataStore) {
    return new UserRepositoryImpl(api, sessionDataStore);
  }
}
