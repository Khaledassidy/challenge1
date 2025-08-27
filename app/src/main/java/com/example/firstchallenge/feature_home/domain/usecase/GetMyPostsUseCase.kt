package com.example.firstchallenge.feature_home.domain.usecase

import com.example.firstchallenge.core.usecase.SuspendableUseCase
import com.example.firstchallenge.feature_home.domain.model.MyPost
import com.example.firstchallenge.feature_home.domain.repository.PostsRepository
import javax.inject.Inject
import javax.inject.Singleton

class GetMyPostsUseCase @Inject constructor(private val repository: PostsRepository):SuspendableUseCase<Result<List<MyPost>>,Unit>() {

    override suspend fun performAction(params: Unit): Result<List<MyPost>> {
        return repository.getPosts()
    }

}