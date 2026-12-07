package com.example.testapp.data.network.model

import com.example.testapp.domain.model.Post
import com.example.testapp.domain.model.PostDetails

data class PostDetailsResponse(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String,
) {
    fun toDomain() = PostDetails(userId = userId, id = id, title = title, body = body)
}
