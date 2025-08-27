package com.example.firstchallenge.feature_home.domain.usecase

import com.example.firstchallenge.core.model.User
import com.example.firstchallenge.core.usecase.SuspendableUseCase
import com.example.firstchallenge.feature_home.domain.repository.HomeRepository
import javax.inject.Singleton

class GetUserUseCase(
    private val repository: HomeRepository
) : SuspendableUseCase<Result<User?>, Unit>() {

    override suspend fun performAction(params: Unit): Result<User?> {
        return repository.getUser()
    }
}