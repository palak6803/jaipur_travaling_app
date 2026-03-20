package com.jaipur.tourism.di;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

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
    "cast"
})
public final class NetworkModule_ProvideOkHttpFactory implements Factory<OkHttpClient> {
  private final Provider<DataStore<Preferences>> dataStoreProvider;

  public NetworkModule_ProvideOkHttpFactory(Provider<DataStore<Preferences>> dataStoreProvider) {
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public OkHttpClient get() {
    return provideOkHttp(dataStoreProvider.get());
  }

  public static NetworkModule_ProvideOkHttpFactory create(
      Provider<DataStore<Preferences>> dataStoreProvider) {
    return new NetworkModule_ProvideOkHttpFactory(dataStoreProvider);
  }

  public static OkHttpClient provideOkHttp(DataStore<Preferences> dataStore) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideOkHttp(dataStore));
  }
}
