package com.example.emailcategorizer

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.emailcategorizer.model.Email


@Composable
fun EmailCard(email: Email) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = when (email.category) {
                "Spam" -> Color.Red.copy(alpha = 0.2f)
                "Selected" -> Color.Green.copy(alpha = 0.2f)
                "Rejected" -> Color.Gray.copy(alpha = 0.2f)
                "PENDING" -> Color.Yellow.copy(alpha = 0.2f)
                else -> Color.White
            }
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = email.body)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Category: ${email.category}")
        }
    }
}

