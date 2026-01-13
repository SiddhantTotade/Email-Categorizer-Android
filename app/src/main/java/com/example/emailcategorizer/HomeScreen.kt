package com.example.emailcategorizer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.emailcategorizer.model.Email
import com.example.emailcategorizer.viewmodel.EmailViewModel

@Composable
fun HomeScreen(accessToken: String) {
    val viewModel: EmailViewModel = viewModel()

    val emails by viewModel.getEmails().observeAsState(emptyList())
    val isLoading by viewModel.isLoading().observeAsState(true)

    LaunchedEffect(accessToken) {
        viewModel.fetchEmails(accessToken)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (isLoading) {
            // Centered loader
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = MaterialTheme.colorScheme.primary
            )
        } else if (emails.isEmpty()) {
            // Show empty state
            Text(
                text = "No emails found",
                modifier = Modifier.align(Alignment.Center),
                style = MaterialTheme.typography.bodyMedium
            )
        } else {
            // Email list
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(emails) { email: Email ->
                    EmailCard(email)
                }
            }
        }
    }
}
