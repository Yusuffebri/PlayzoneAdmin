package com.playzone.admin.data.repository;

import com.playzone.admin.data.remote.AdminFirebaseService;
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
    "cast",
    "deprecation"
})
public final class AdminRepository_Factory implements Factory<AdminRepository> {
  private final Provider<AdminFirebaseService> serviceProvider;

  public AdminRepository_Factory(Provider<AdminFirebaseService> serviceProvider) {
    this.serviceProvider = serviceProvider;
  }

  @Override
  public AdminRepository get() {
    return newInstance(serviceProvider.get());
  }

  public static AdminRepository_Factory create(Provider<AdminFirebaseService> serviceProvider) {
    return new AdminRepository_Factory(serviceProvider);
  }

  public static AdminRepository newInstance(AdminFirebaseService service) {
    return new AdminRepository(service);
  }
}
