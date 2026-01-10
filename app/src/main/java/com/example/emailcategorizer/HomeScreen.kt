package com.example.emailcategorizer

import android.content.Context
import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(context: Context) {
    val scope = rememberCoroutineScope()
    var emails by remember { mutableStateOf(listOf<Email>()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        emails = fetchEmails(context)
        Log.d("HomeScreen", "Fetched emails: $emails")
        isLoading = false
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "Your Emails",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )

        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(emails) { email ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = when (email.category) {
                                "Spam" -> Color.Red.copy(alpha = 0.2f)
                                "Selected" -> Color.Green.copy(alpha = 0.2f)
                                "Rejected" -> Color.Gray.copy(alpha = 0.2f)
                                else -> Color.White
                            }
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "Snippet: ${email.snippet}")
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = "Category: ${email.category}", color = Color.Black)
                        }
                    }
                }
            }
        }
    }
}
