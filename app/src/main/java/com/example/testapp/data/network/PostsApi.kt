package com.example.testapp.data.network

import com.example.testapp.data.network.model.PostDetailsResponse
import com.example.testapp.data.network.model.PostResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface PostsApi {

    @GET("posts")
    suspend fun getAll() : Response<List<PostResponse>>

    @GET("posts/{id}")
    suspend fun get(@Path("id") id: Int) : Response<PostDetailsResponse>
}