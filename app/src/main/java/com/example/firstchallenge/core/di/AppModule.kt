package com.example.firstchallenge.core.di

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.example.firstchallenge.core.storage.PrefsManager
import com.example.firstchallenge.feature_authntication.data.Repository.LoginRepositoryImpl
import com.example.firstchallenge.feature_authntication.domain.repository.LoginRepository
import com.example.firstchallenge.feature_authntication.domain.usecase.LoginUseCase
import com.example.firstchallenge.feature_home.data.repository.HomeRepositoryImpl
import com.example.firstchallenge.feature_home.data.repository.PostsRepositoryImpl
import com.example.firstchallenge.feature_home.domain.repository.HomeRepository
import com.example.firstchallenge.feature_home.domain.repository.PostsRepository
import com.example.firstchallenge.feature_home.domain.usecase.GetMyPostsUseCase
import com.example.firstchallenge.feature_home.domain.usecase.GetUserUseCase
import com.example.firstchallenge.feature_home.domain.usecase.LogoutUseCase
import com.example.firstchallenge.feature_splash.data.Repository.SplashRepositoryImpl
import com.example.firstchallenge.feature_splash.domain.repository.SplashRepository
import com.example.firstchallenge.feature_splash.domain.usecase.SplashUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {


    @Provides
    @Singleton
    fun provideMasterKey(@ApplicationContext context: Context): MasterKey {
        return MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()
    }

    @Provides
    @Singleton
    fun provideEncryptedSharedPreferences(
        @ApplicationContext context: Context,
        masterKey: MasterKey
    ): SharedPreferences {
        return EncryptedSharedPreferences.create(
            context,
            "my_prefs",
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }

    @Provides
    @Singleton
    fun LoginRepository(prefsManager: PrefsManager): LoginRepository {
        return LoginRepositoryImpl(prefsManager)
    }

    @Provides
    @Singleton
    fun SplashRepository(prefsManager: PrefsManager): SplashRepository {
        return SplashRepositoryImpl(prefsManager)
    }


    @Provides
    @Singleton
    fun provideHomeRepository(prefsManager: PrefsManager): HomeRepository {
        return HomeRepositoryImpl(prefsManager)
    }

    @Provides
    @Singleton
    fun providePostsRepository(client: OkHttpClient): PostsRepository {
        return PostsRepositoryImpl(client)
    }

    @Provides
    @Singleton
    fun provideLoginUseCase(repository:LoginRepository) = LoginUseCase(repository)

    @Provides
    @Singleton
    fun provideSplashUseCase(repository:SplashRepository) = SplashUseCase(repository)

    @Provides
    @Singleton
    fun provideGetUserUseCase(repository: HomeRepository) = GetUserUseCase(repository)



    @Provides
    @Singleton
    fun provideLogoutUseCase(repository: HomeRepository) = LogoutUseCase(repository)

    @Provides
    @Singleton
    fun provideGetMyUseCase(repository: PostsRepository) = GetMyPostsUseCase(repository)
}