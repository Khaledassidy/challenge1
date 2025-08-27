package com.example.firstchallenge.feature_splash.domain.repository

interface SplashRepository {
    suspend fun isLoggedIn(): Result<Boolean>
}