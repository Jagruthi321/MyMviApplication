package com.example.myappmvi.data.model

data class PostResponse(
    val id: Int,
    val title: String,
    val body: String,
    val userId: Int
)