package com.playzone.admin.ui.viewmodel;

import android.app.Application;
import com.playzone.admin.data.repository.AdminRepository;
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
    "cast",
    "deprecation"
})
public final class AdminBookingViewModel_Factory implements Factory<AdminBookingViewModel> {
  private final Provider<AdminRepository> repositoryProvider;

  private final Provider<Application> applicationProvider;

  public AdminBookingViewModel_Factory(Provider<AdminRepository> repositoryProvider,
      Provider<Application> applicationProvider) {
    this.repositoryProvider = repositoryProvider;
    this.applicationProvider = applicationProvider;
  }

  @Override
  public AdminBookingViewModel get() {
    return newInstance(repositoryProvider.get(), applicationProvider.get());
  }

  public static AdminBookingViewModel_Factory create(Provider<AdminRepository> repositoryProvider,
      Provider<Application> applicationProvider) {
    return new AdminBookingViewModel_Factory(repositoryProvider, applicationProvider);
  }

  public static AdminBookingViewModel newInstance(AdminRepository repository,
      Application application) {
    return new AdminBookingViewModel(repository, application);
  }
}
