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

    // UI sends user actions here
    fun handleIntent(intent: UserIntent) {
        when (intent) {
            is UserIntent.FetchUser -> fetchUser()
            is UserIntent.CreatePost -> createPost()
        }
    }

    private fun fetchUser() {
        viewModelScope.launch {              // wakes up suspend function
            _uiState.value = UserUiState.Loading

            try {
                val user = repository.getUser()   // calls suspend fun
                _uiState.value = UserUiState.UserSuccess(user)  // happy path

            } catch (e: Exception) {
                _uiState.value = UserUiState.Error("Error: ${e.message}")  // failure path
            }
        }
    }

    private fun createPost() {
        viewModelScope.launch {
            _uiState.value = UserUiState.Loading

            try {
                val post = repository.createPost()
                _uiState.value = UserUiState.PostSuccess(post)  // happy path

            } catch (e: Exception) {
                _uiState.value = UserUiState.Error("Error: ${e.message}")  // failure path
            }
        }
    }
}