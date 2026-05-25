package com.playzone.admin.ui.viewmodel;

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
public final class AdminAuthViewModel_Factory implements Factory<AdminAuthViewModel> {
  private final Provider<AdminRepository> repositoryProvider;

  public AdminAuthViewModel_Factory(Provider<AdminRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public AdminAuthViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static AdminAuthViewModel_Factory create(Provider<AdminRepository> repositoryProvider) {
    return new AdminAuthViewModel_Factory(repositoryProvider);
  }

  public static AdminAuthViewModel newInstance(AdminRepository repository) {
    return new AdminAuthViewModel(repository);
  }
}
