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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.emailcategorizer.viewmodel.EmailViewModel

@Composable
fun HomeScreen(accessToken: String) {

    val viewModel: EmailViewModel = viewModel()

    val emails by viewModel.getEmails().observeAsState(emptyList())
    val loading by viewModel.isLoading().observeAsState(false)

    LaunchedEffect(accessToken) {
        viewModel.fetchEmails(accessToken)
    }

    Column {
        if (loading) {
            Text("Loading emails...")
        } else {
            LazyColumn {
                items(emails) { email ->
                    Text("From: ${email.from}")
                    Text("Subject: ${email.subject}")
                    Divider()
                }
            }
        }
    }
}
