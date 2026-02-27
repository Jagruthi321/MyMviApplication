package com.example.myappmvi.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                UserScreen()
            }
        }
    }
}

@Composable
fun UserScreen(
    viewModel: MainViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "MVI Architecture Demo",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Button sends Intent to ViewModel
        Button(onClick = {
            viewModel.handleIntent(UserIntent.FetchUser)
        }) {
            Text("GET User Details")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            viewModel.handleIntent(UserIntent.CreatePost)
        }) {
            Text("POST Create Post")
        }

        Spacer(modifier = Modifier.height(32.dp))

        // UI reacts to state
        when (val state = uiState) {

            is UserUiState.Idle -> {
                Text("Press a button to start!")
            }

            is UserUiState.Loading -> {
                CircularProgressIndicator()
                Spacer(modifier = Modifier.height(8.dp))
                Text("Loading...")
            }

            is UserUiState.UserSuccess -> {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("✅ User Fetched!",
                            style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Name: ${state.user.name}")
                        Text("Email: ${state.user.email}")
                        Text("Phone: ${state.user.phone}")
                    }
                }
            }

            is UserUiState.PostSuccess -> {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("✅ Post Created!",
                            style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Post ID: ${state.post.id}")
                        Text("Title: ${state.post.title}")
                        Text("Body: ${state.post.body}")
                    }
                }
            }

            is UserUiState.Error -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("❌ Something went wrong!",
                            style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(state.message)
                    }
                }
            }
        }
    }
}
