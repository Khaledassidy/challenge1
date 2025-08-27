package com.example.firstchallenge.feature_home.presentation.state

import com.example.firstchallenge.feature_home.domain.model.MyPost

data class MyPostsState(
    val isLoading: Boolean = false,
    val posts: List<MyPost> = emptyList(),
    val error: String? = null,
)
