package com.example.emailcategorizer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.emailcategorizer.model.Email
import com.example.emailcategorizer.viewmodel.EmailViewModel

@Composable
fun HomeScreen() {
    val viewModel: EmailViewModel = viewModel()
    val emails by viewModel.getEmails().observeAsState(emptyList())
    val isLoading by viewModel.isLoading().observeAsState(true)
    val isPaging by viewModel.isPaging().observeAsState(false)

    LaunchedEffect(Unit) {
        viewModel.fetchInitialEmails()
    }

    LazyColumn {
        itemsIndexed(emails) { index, email ->
            EmailCard(email)

            if (index == emails.lastIndex && viewModel.hasNextPage() && !isPaging) {
                LaunchedEffect(emails.size) {
                    viewModel.fetchMoreEmails()
                }
            }
        }

        if (isPaging) {
            item {
                Box(modifier = Modifier.fillMaxWidth().padding(12.dp),
                    contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(Modifier.size(24.dp))
                }
            }
        }
    }

}
