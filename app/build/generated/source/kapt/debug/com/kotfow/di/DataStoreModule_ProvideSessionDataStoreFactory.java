package com.kotfow.di;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import com.kotfow.data.local.SessionDataStore;
import com.squareup.moshi.Moshi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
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
public final class DataStoreModule_ProvideSessionDataStoreFactory implements Factory<SessionDataStore> {
  private final Provider<DataStore<Preferences>> dataStoreProvider;

  private final Provider<Moshi> moshiProvider;

  private DataStoreModule_ProvideSessionDataStoreFactory(
      Provider<DataStore<Preferences>> dataStoreProvider, Provider<Moshi> moshiProvider) {
    this.dataStoreProvider = dataStoreProvider;
    this.moshiProvider = moshiProvider;
  }

  @Override
  public SessionDataStore get() {
    return provideSessionDataStore(dataStoreProvider.get(), moshiProvider.get());
  }

  public static DataStoreModule_ProvideSessionDataStoreFactory create(
      Provider<DataStore<Preferences>> dataStoreProvider, Provider<Moshi> moshiProvider) {
    return new DataStoreModule_ProvideSessionDataStoreFactory(dataStoreProvider, moshiProvider);
  }

  public static SessionDataStore provideSessionDataStore(DataStore<Preferences> dataStore,
      Moshi moshi) {
    return Preconditions.checkNotNullFromProvides(DataStoreModule.INSTANCE.provideSessionDataStore(dataStore, moshi));
  }
}
