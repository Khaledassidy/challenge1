package com.example.firstchallenge.feature_home.data.repository

import android.util.Log
import com.example.firstchallenge.feature_home.data.dto.PostDTO
import com.example.firstchallenge.feature_home.data.mapper.toDomain
import com.example.firstchallenge.feature_home.domain.model.MyPost
import com.example.firstchallenge.feature_home.domain.repository.PostsRepository
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Request
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PostsRepositoryImpl @Inject constructor(
    private val client: OkHttpClient
) : PostsRepository {

    override suspend fun getPosts(): Result<List<MyPost>> = runCatching {

        val request = Request.Builder()
            .url("https://jsonplaceholder.typicode.com/posts")
            .build()

        val postsDto: List<PostDTO> = client.newCall(request).execute().use { response ->
            if (!response.isSuccessful) throw Exception("HTTP ${response.code}")
            val body = response.body!!.string()
            Log.d("khaledassidi", body)
            Json.decodeFromString(body)

        }

        postsDto.map { it.toDomain() }

    }

}