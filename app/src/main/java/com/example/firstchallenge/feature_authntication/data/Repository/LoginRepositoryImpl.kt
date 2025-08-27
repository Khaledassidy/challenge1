package com.example.firstchallenge.feature_authntication.data.Repository

import com.example.firstchallenge.core.model.User
import com.example.firstchallenge.core.storage.PrefsManager
import com.example.firstchallenge.feature_authntication.domain.repository.LoginRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LoginRepositoryImpl@Inject constructor(private val prefsManager: PrefsManager):LoginRepository {


    override suspend fun login(user: User): Result<Unit> = runCatching {
        prefsManager.login(user)
    }


}