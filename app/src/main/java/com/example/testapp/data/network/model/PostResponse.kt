package com.example.testapp.data.network.model

import com.example.testapp.domain.model.Post

data class PostResponse(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String,
) {
    fun toDomain() = Post(userId = userId, id = id, title = title, body = body)
}
