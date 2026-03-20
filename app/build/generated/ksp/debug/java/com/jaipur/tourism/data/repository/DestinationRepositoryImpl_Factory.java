package com.jaipur.tourism.data.repository;

import com.jaipur.tourism.data.local.dao.DestinationDao;
import com.jaipur.tourism.data.remote.JaipurApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class DestinationRepositoryImpl_Factory implements Factory<DestinationRepositoryImpl> {
  private final Provider<DestinationDao> daoProvider;

  private final Provider<JaipurApiService> apiProvider;

  public DestinationRepositoryImpl_Factory(Provider<DestinationDao> daoProvider,
      Provider<JaipurApiService> apiProvider) {
    this.daoProvider = daoProvider;
    this.apiProvider = apiProvider;
  }

  @Override
  public DestinationRepositoryImpl get() {
    return newInstance(daoProvider.get(), apiProvider.get());
  }

  public static DestinationRepositoryImpl_Factory create(Provider<DestinationDao> daoProvider,
      Provider<JaipurApiService> apiProvider) {
    return new DestinationRepositoryImpl_Factory(daoProvider, apiProvider);
  }

  public static DestinationRepositoryImpl newInstance(DestinationDao dao, JaipurApiService api) {
    return new DestinationRepositoryImpl(dao, api);
  }
}
