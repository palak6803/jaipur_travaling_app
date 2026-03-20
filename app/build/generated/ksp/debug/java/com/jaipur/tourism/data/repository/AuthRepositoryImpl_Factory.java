package com.jaipur.tourism.data.repository;

import android.content.Context;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import com.jaipur.tourism.data.remote.JaipurApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class AuthRepositoryImpl_Factory implements Factory<AuthRepositoryImpl> {
  private final Provider<JaipurApiService> apiProvider;

  private final Provider<DataStore<Preferences>> dataStoreProvider;

  private final Provider<Context> contextProvider;

  public AuthRepositoryImpl_Factory(Provider<JaipurApiService> apiProvider,
      Provider<DataStore<Preferences>> dataStoreProvider, Provider<Context> contextProvider) {
    this.apiProvider = apiProvider;
    this.dataStoreProvider = dataStoreProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public AuthRepositoryImpl get() {
    return newInstance(apiProvider.get(), dataStoreProvider.get(), contextProvider.get());
  }

  public static AuthRepositoryImpl_Factory create(Provider<JaipurApiService> apiProvider,
      Provider<DataStore<Preferences>> dataStoreProvider, Provider<Context> contextProvider) {
    return new AuthRepositoryImpl_Factory(apiProvider, dataStoreProvider, contextProvider);
  }

  public static AuthRepositoryImpl newInstance(JaipurApiService api,
      DataStore<Preferences> dataStore, Context context) {
    return new AuthRepositoryImpl(api, dataStore, context);
  }
}
