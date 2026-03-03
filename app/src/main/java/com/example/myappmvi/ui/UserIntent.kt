package com.example.myappmvi.ui

/*sealed class UserIntent {
    object FetchUser : UserIntent()
    object CreatePost : UserIntent()
}*/
sealed class UserIntent {
    object FetchUser : UserIntent()
    data class CreatePost(
        val title: String,
        val body: String
    ) : UserIntent()
}