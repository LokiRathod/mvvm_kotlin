package com.kotfow.data.local;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import com.squareup.moshi.Moshi;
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
public final class SessionDataStore_Factory implements Factory<SessionDataStore> {
  private final Provider<DataStore<Preferences>> dataStoreProvider;

  private final Provider<Moshi> moshiProvider;

  private SessionDataStore_Factory(Provider<DataStore<Preferences>> dataStoreProvider,
      Provider<Moshi> moshiProvider) {
    this.dataStoreProvider = dataStoreProvider;
    this.moshiProvider = moshiProvider;
  }

  @Override
  public SessionDataStore get() {
    return newInstance(dataStoreProvider.get(), moshiProvider.get());
  }

  public static SessionDataStore_Factory create(Provider<DataStore<Preferences>> dataStoreProvider,
      Provider<Moshi> moshiProvider) {
    return new SessionDataStore_Factory(dataStoreProvider, moshiProvider);
  }

  public static SessionDataStore newInstance(DataStore<Preferences> dataStore, Moshi moshi) {
    return new SessionDataStore(dataStore, moshi);
  }
}
