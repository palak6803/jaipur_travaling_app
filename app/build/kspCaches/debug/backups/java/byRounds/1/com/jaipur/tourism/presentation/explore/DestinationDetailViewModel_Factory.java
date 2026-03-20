package com.jaipur.tourism.presentation.explore;

import com.jaipur.tourism.domain.repository.DestinationRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class DestinationDetailViewModel_Factory implements Factory<DestinationDetailViewModel> {
  private final Provider<DestinationRepository> repoProvider;

  public DestinationDetailViewModel_Factory(Provider<DestinationRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public DestinationDetailViewModel get() {
    return newInstance(repoProvider.get());
  }

  public static DestinationDetailViewModel_Factory create(
      Provider<DestinationRepository> repoProvider) {
    return new DestinationDetailViewModel_Factory(repoProvider);
  }

  public static DestinationDetailViewModel newInstance(DestinationRepository repo) {
    return new DestinationDetailViewModel(repo);
  }
}
