package com.jaipur.tourism.di;

import com.jaipur.tourism.data.local.AppDatabase;
import com.jaipur.tourism.data.local.dao.DestinationDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "cast"
})
public final class AppModule_ProvideDestinationDaoFactory implements Factory<DestinationDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideDestinationDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public DestinationDao get() {
    return provideDestinationDao(dbProvider.get());
  }

  public static AppModule_ProvideDestinationDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideDestinationDaoFactory(dbProvider);
  }

  public static DestinationDao provideDestinationDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideDestinationDao(db));
  }
}
