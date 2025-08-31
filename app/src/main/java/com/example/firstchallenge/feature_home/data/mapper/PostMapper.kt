package com.example.firstchallenge.feature_home.data.mapper

import com.example.firstchallenge.feature_home.data.dto.PostDTO
import com.example.firstchallenge.feature_home.domain.model.MyPost

fun PostDTO.toDomain(): MyPost {
    return MyPost(id = id, title = title, body = body)
}