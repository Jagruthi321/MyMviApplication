package com.example.myappmvi.data.repository

import com.example.myappmvi.data.api.ApiService
import com.example.myappmvi.data.model.PostRequest
import com.example.myappmvi.data.model.PostResponse
import com.example.myappmvi.data.model.User
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val apiService: ApiService
) {

    suspend fun getUser(): User {
        return apiService.getUser()
    }
    /*suspend fun createPost(): PostResponse {
        val request = PostRequest(
            title = "Hello",
            body = "This is a test post",
            userId = 5
        )
        return apiService.createPost(request)
    }*/
    suspend fun createPost(title: String, body: String): PostResponse {
        val request = PostRequest(
            title = title,
            body = body,
            userId = 1
        )
        return apiService.createPost(request)
    }
}