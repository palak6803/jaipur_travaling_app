package com.jaipur.tourism.di;

import com.jaipur.tourism.data.local.AppDatabase;
import com.jaipur.tourism.data.local.dao.HotelDao;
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
public final class AppModule_ProvideHotelDaoFactory implements Factory<HotelDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideHotelDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public HotelDao get() {
    return provideHotelDao(dbProvider.get());
  }

  public static AppModule_ProvideHotelDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideHotelDaoFactory(dbProvider);
  }

  public static HotelDao provideHotelDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideHotelDao(db));
  }
}
