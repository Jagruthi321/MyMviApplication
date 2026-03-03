package com.example.myappmvi.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import dagger.hilt.android.AndroidEntryPoint

val BrightBlue = Color(0xFF1976D2)
val LightBlueCard = Color(0xFFE3F2FD)
val LightBluePostCard = Color(0xFFBBDEFB)
val DarkBlueText = Color(0xFF0D47A1)

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = BrightBlue,
                    secondary = LightBlueCard,
                    errorContainer = Color(0xFFFFCDD2)
                )
            ) {
                UserScreen()
            }
        }
    }
}

@Composable
fun UserScreen(viewModel: MainViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    // State to hold what user types
    var title by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "MVI Architecture Demo",
            style = MaterialTheme.typography.headlineSmall,
            color = DarkBlueText
        )

        Spacer(modifier = Modifier.height(32.dp))

        // GET Button - no change
        Button(
            onClick = { viewModel.handleIntent(UserIntent.FetchUser) },
            colors = ButtonDefaults.buttonColors(containerColor = BrightBlue)
        ) {
            Text("GET User Details", color = Color.White)
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Title input field
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },   // updates as user types
            label = { Text("Enter Title") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Body input field
        OutlinedTextField(
            value = body,
            onValueChange = { body = it },    // updates as user types
            label = { Text("Enter Body") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3                       // taller field for body
        )

        Spacer(modifier = Modifier.height(12.dp))

        // POST Button - sends user entered values
        Button(
            onClick = {
                // simple validation
                if (title.isNotEmpty() && body.isNotEmpty()) {
                    viewModel.handleIntent(
                        UserIntent.CreatePost(
                            title = title,   // ← what user typed
                            body = body      // ← what user typed
                        )
                    )
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (title.isNotEmpty() && body.isNotEmpty())
                    Color(0xFF1565C0)   // blue when fields filled
                else
                    Color.Gray         // gray when fields empty
            )
        ) {
            Text("POST Create Post", color = Color.White)
        }

        Spacer(modifier = Modifier.height(32.dp))

        // States - no change needed here
        when (val state = uiState) {

            is UserUiState.Idle -> {
                Text("Press a button to start!", color = DarkBlueText)
            }

            is UserUiState.Loading -> {
                CircularProgressIndicator(color = BrightBlue)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Loading...", color = DarkBlueText)
            }

            is UserUiState.UserSuccess -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = LightBlueCard)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("✅ User Fetched!", color = DarkBlueText,
                            style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Name: ${state.user.name}")
                        Text("Email: ${state.user.email}")
                        Text("Phone: ${state.user.phone}")
                    }
                }
            }

            is UserUiState.PostSuccess -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = LightBlueCard)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("✅ Post Created!", color = DarkBlueText,
                            style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Post ID: ${state.post.id}")
                        Text("Title: ${state.post.title}")   // shows what user typed
                        Text("Body: ${state.post.body}")     // shows what user typed
                    }
                }
            }

            is UserUiState.Error -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFCDD2)
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Something went wrong!",
                            color = Color(0xFFB71C1C),
                            style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(state.message, color = Color(0xFFB71C1C))
                    }
                }
            }
        }
    }
}
