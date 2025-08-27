package com.example.firstchallenge.feature_authntication.domain.usecase

import com.example.firstchallenge.core.model.User
import com.example.firstchallenge.core.usecase.SuspendableUseCase
import com.example.firstchallenge.feature_authntication.domain.repository.LoginRepository

class LoginUseCase(
    private val repository: LoginRepository
) : SuspendableUseCase<Result<Unit>, User>() {


    override suspend fun performAction(params: User): Result<Unit> {
        return repository.login(params)

    }


}