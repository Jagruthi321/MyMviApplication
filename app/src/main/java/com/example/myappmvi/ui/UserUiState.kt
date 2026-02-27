package com.example.myappmvi.ui

import com.example.myappmvi.data.model.PostResponse
import com.example.myappmvi.data.model.User

// All possible screen states
sealed class UserUiState {
    object Idle : UserUiState()
    object Loading : UserUiState()
    data class UserSuccess(val user: User) : UserUiState()
    data class PostSuccess(val post: PostResponse) : UserUiState()
    data class Error(val message: String) : UserUiState()
}