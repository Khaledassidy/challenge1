package com.example.firstchallenge.feature_home.presentation.event

sealed class MyPostEffect {
    data class ShowSnackbar(val message: String) : MyPostEffect()


}