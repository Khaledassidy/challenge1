package com.example.firstchallenge.feature_home.domain.repository

import com.example.firstchallenge.feature_home.domain.model.MyPost

interface PostsRepository {

    suspend fun getPosts(): Result<List<MyPost>>

}