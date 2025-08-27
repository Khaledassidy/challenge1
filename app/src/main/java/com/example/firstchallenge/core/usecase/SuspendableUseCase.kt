package com.example.firstchallenge.core.usecase

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

abstract class SuspendableUseCase<T, in Params>(
    private val coroutineDispatcher: CoroutineDispatcher = Dispatchers.IO
) {
    private suspend fun execute(params: Params): T = withContext(coroutineDispatcher) {
        performAction(params)
    }

    protected abstract suspend fun performAction(params: Params): T

    suspend operator fun invoke(params: Params): T = execute(params)
}
