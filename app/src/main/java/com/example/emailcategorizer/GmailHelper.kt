package com.example.emailcategorizer

import android.content.Context
import com.google.android.gms.auth.api.signin.GoogleSignIn
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject

data class Email(
    val id: String,
    val snippet: String,
    var category: String = "Other"
)

suspend fun fetchEmails(context: Context): List<Email> = withContext(Dispatchers.IO) {
    val account = GoogleSignIn.getLastSignedInAccount(context) ?: return@withContext emptyList()
    val token = account.idToken ?: return@withContext emptyList()

    val client = OkHttpClient()
    val request = Request.Builder()
        .url("https://gmail.googleapis.com/gmail/v1/users/me/messages?maxResults=20") // limit to 20 for testing
        .addHeader("Authorization", "Bearer $token")
        .build()

    val response = client.newCall(request).execute()
    if (!response.isSuccessful) return@withContext emptyList()

    val body = response.body?.string() ?: return@withContext emptyList()
    val messagesJson = JSONObject(body).optJSONArray("messages") ?: return@withContext emptyList()

    val emails = mutableListOf<Email>()

    for (i in 0 until messagesJson.length()) {
        val messageId = messagesJson.getJSONObject(i).getString("id")
        val msgRequest = Request.Builder()
            .url("https://gmail.googleapis.com/gmail/v1/users/me/messages/$messageId?format=metadata&metadataHeaders=Subject")
            .addHeader("Authorization", "Bearer $token")
            .build()
        val msgResponse = client.newCall(msgRequest).execute()
        val msgBody = msgResponse.body?.string() ?: continue
        val msgJson = JSONObject(msgBody)
        val snippet = msgJson.optString("snippet", "")
        emails.add(Email(id = messageId, snippet = snippet))
    }

    emails.forEach { email ->
        val lower = email.snippet.lowercase()
        email.category = when {
            "spam" in lower -> "Spam"
            "selected" in lower -> "Selected"
            "rejected" in lower -> "Rejected"
            else -> "Other"
        }
    }

    return@withContext emails
}
