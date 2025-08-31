package com.example.firstchallenge.feature_splash.domain.usecase

import com.example.firstchallenge.core.usecase.SuspendableUseCase
import com.example.firstchallenge.feature_splash.domain.repository.SplashRepository

class SplashUseCase(
    private val repository: SplashRepository
) : SuspendableUseCase<Result<Boolean>, Unit>() {


    override suspend fun performAction(params: Unit): Result<Boolean> {
        return repository.isLoggedIn()
    }


}