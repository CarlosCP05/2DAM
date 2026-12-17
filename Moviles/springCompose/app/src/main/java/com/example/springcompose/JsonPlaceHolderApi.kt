package com.example.springcompose

import retrofit2.http.GET

interface JsonPlaceHolderApi {
    @GET("posts")
    suspend fun getPost(): List<Post>
}