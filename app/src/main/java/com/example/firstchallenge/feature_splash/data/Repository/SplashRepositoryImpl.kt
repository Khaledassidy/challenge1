package com.example.firstchallenge.feature_splash.data.Repository

import com.example.firstchallenge.core.storage.PrefsManager
import com.example.firstchallenge.feature_splash.domain.repository.SplashRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SplashRepositoryImpl @Inject constructor(private val prefsManager: PrefsManager) :
    SplashRepository {

    override suspend fun isLoggedIn(): Result<Boolean> = runCatching {
        prefsManager.checkLogin()
    }
}