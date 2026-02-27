package com.example.myappmvi.data.api

import com.example.myappmvi.data.model.PostRequest
import com.example.myappmvi.data.model.PostResponse
import com.example.myappmvi.data.model.User
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @GET("users/1")
    suspend fun getUser(): User

    @POST("posts")
    suspend fun createPost(@Body request: PostRequest): PostResponse
}