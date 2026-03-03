package com.example.myappmvi.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myappmvi.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UserUiState>(UserUiState.Idle)
    val uiState: StateFlow<UserUiState> = _uiState

    fun handleIntent(intent: UserIntent) {
        when (intent) {
            is UserIntent.FetchUser -> fetchUser()
            is UserIntent.CreatePost -> createPost(intent.title, intent.body) }
    }

    private fun fetchUser() {
        viewModelScope.launch {
            _uiState.value = UserUiState.Loading
            try {
                val user = repository.getUser()
                _uiState.value = UserUiState.UserSuccess(user)
            } catch (e: Exception) {
                _uiState.value = UserUiState.Error("Error: ${e.message}")
            }
        }
    }

    private fun createPost(title: String, body: String) {
        viewModelScope.launch {
            _uiState.value = UserUiState.Loading
            try {
                val post = repository.createPost(title, body)  // pass to repository
                _uiState.value = UserUiState.PostSuccess(post)
            } catch (e: Exception) {
                _uiState.value = UserUiState.Error("Error: ${e.message}")
            }
        }
    }
}