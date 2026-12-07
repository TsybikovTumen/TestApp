package com.example.testapp.data

import com.example.testapp.data.network.PostsApi
import com.example.testapp.domain.PostsRepository
import com.example.testapp.domain.model.Post
import com.example.testapp.domain.model.PostDetails
import retrofit2.HttpException

class PostsRepositoryImpl(
    private val api: PostsApi,
) : PostsRepository {
    override suspend fun getAll(): List<Post> {
        val response = api.getAll()
        if (!response.isSuccessful) throw HttpException(response)
        return checkNotNull(response.body()).map { it.toDomain() }
    }

    override suspend fun get(id: Int): PostDetails {
        val response = api.get(id)
        if (!response.isSuccessful) throw HttpException(response)
        return checkNotNull(response.body()).toDomain()
    }
}
