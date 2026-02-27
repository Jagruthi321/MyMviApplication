package com.example.myappmvi.data.repository

import com.example.myappmvi.data.api.ApiService
import com.example.myappmvi.data.model.PostRequest
import com.example.myappmvi.data.model.PostResponse
import com.example.myappmvi.data.model.User
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val apiService: ApiService
) {
    // suspend function for GET API
    suspend fun getUser(): User {
        return apiService.getUser()
    }

    // suspend function for POST API
    suspend fun createPost(): PostResponse {
        val request = PostRequest(
            title = "Hello from MVI",
            body = "This is a test post",
            userId = 1
        )
        return apiService.createPost(request)
    }
}