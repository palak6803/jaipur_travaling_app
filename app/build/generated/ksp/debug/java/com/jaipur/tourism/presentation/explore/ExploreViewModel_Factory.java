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
public final class ExploreViewModel_Factory implements Factory<ExploreViewModel> {
  private final Provider<DestinationRepository> destinationRepositoryProvider;

  public ExploreViewModel_Factory(Provider<DestinationRepository> destinationRepositoryProvider) {
    this.destinationRepositoryProvider = destinationRepositoryProvider;
  }

  @Override
  public ExploreViewModel get() {
    return newInstance(destinationRepositoryProvider.get());
  }

  public static ExploreViewModel_Factory create(
      Provider<DestinationRepository> destinationRepositoryProvider) {
    return new ExploreViewModel_Factory(destinationRepositoryProvider);
  }

  public static ExploreViewModel newInstance(DestinationRepository destinationRepository) {
    return new ExploreViewModel(destinationRepository);
  }
}
