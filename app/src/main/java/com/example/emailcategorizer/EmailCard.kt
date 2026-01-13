package com.example.emailcategorizer

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.emailcategorizer.model.Email

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmailCard(email: Email) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = email.from ?: "Unknown", maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(text = email.subject ?: "No subject", maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(text = email.body ?: "No content", maxLines = 2, overflow = TextOverflow.Ellipsis)
            Text(text = "Category: ${email.category ?: "PENDING"}")
        }
    }
}
