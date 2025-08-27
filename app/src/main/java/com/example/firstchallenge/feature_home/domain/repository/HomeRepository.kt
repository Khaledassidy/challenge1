package com.example.firstchallenge.feature_home.domain.repository

import com.example.firstchallenge.core.model.User

interface HomeRepository {
    suspend fun getUser(): Result<User?>
    suspend fun logout(): Result<Unit>

}