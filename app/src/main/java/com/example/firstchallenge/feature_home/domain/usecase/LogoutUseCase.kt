package com.example.firstchallenge.feature_home.domain.usecase

import com.example.firstchallenge.core.usecase.SuspendableUseCase
import com.example.firstchallenge.feature_home.domain.repository.HomeRepository
import javax.inject.Singleton

class LogoutUseCase(private val repository: HomeRepository) :
    SuspendableUseCase<Result<Unit>, Unit>() {

    override suspend fun performAction(params: Unit): Result<Unit> {
        return repository.logout()
    }
}