package com.example.testapp.domain

import com.example.testapp.domain.model.Post
import com.example.testapp.domain.model.PostDetails

interface PostsRepository {
    suspend fun getAll() : List<Post>
    suspend fun get(id: Int) : PostDetails
}