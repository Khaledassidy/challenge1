package com.example.firstchallenge.feature_home.presentation.event

import com.example.firstchallenge.feature_home.domain.model.MyPost

sealed class MyPostsEvent{
    data object LoadPosts : MyPostsEvent()
    data class OnPostSelected(val post: MyPost) : MyPostsEvent()
    



}