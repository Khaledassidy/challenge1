package com.example.firstchallenge.feature_authntication.domain.repository

import com.example.firstchallenge.core.model.User


interface LoginRepository {

    suspend fun login(user: User): Result<Unit>


}