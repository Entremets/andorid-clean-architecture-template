package com.example.mengmengda.core.data;

import com.example.mengmengda.core.network.api.UserApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class UserRepositoryImpl_Factory implements Factory<UserRepositoryImpl> {
  private final Provider<UserApi> userApiProvider;

  private UserRepositoryImpl_Factory(Provider<UserApi> userApiProvider) {
    this.userApiProvider = userApiProvider;
  }

  @Override
  public UserRepositoryImpl get() {
    return newInstance(userApiProvider.get());
  }

  public static UserRepositoryImpl_Factory create(Provider<UserApi> userApiProvider) {
    return new UserRepositoryImpl_Factory(userApiProvider);
  }

  public static UserRepositoryImpl newInstance(UserApi userApi) {
    return new UserRepositoryImpl(userApi);
  }
}
