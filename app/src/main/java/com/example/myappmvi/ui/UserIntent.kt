package com.example.myappmvi.ui

// Actions user can perform
sealed class UserIntent {
    object FetchUser : UserIntent()
    object CreatePost : UserIntent()
}