package com.example.firstchallenge.feature_home.data.repository

import com.example.firstchallenge.core.model.User
import com.example.firstchallenge.core.storage.PrefsManager
import com.example.firstchallenge.feature_home.domain.repository.HomeRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HomeRepositoryImpl @Inject constructor(
    private val prefsManager: PrefsManager
) : HomeRepository {

    override suspend fun getUser(): Result<User?> = runCatching {
        prefsManager.getUser()
    }

    override suspend fun logout(): Result<Unit> = runCatching {
        prefsManager.logout()
    }
}