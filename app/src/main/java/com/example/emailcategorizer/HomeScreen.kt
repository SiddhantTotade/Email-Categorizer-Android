package com.example.emailcategorizer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import com.example.emailcategorizer.viewmodel.EmailViewModel

@Composable
fun HomeScreen(
    viewModel: EmailViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val emails by viewModel.emails.observeAsState(emptyList())
    val isLoading by viewModel.isLoading.observeAsState(true)

    LaunchedEffect(Unit) {
        viewModel.fetchEmails("me")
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
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(emails) { email ->
                    EmailCard(email)
                }
            }
        }
    }
}
