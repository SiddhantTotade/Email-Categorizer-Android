package com.example.emailcategorizer

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.*
import androidx.lifecycle.lifecycleScope
import com.example.emailcategorizer.ui.theme.EmailCategorizerTheme
import com.google.android.gms.auth.GoogleAuthUtil
import com.google.android.gms.auth.api.signin.*
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.common.api.Scope
import com.google.android.gms.tasks.Task
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.example.emailcategorizer.auth.AuthManager;

class MainActivity : ComponentActivity() {

    private lateinit var googleSignInClient: GoogleSignInClient
    private var accessToken by mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            .requestScopes(Scope("https://www.googleapis.com/auth/gmail.readonly"))
            .requestServerAuthCode(
                "1024805648776-b9sj8orlpm2j1blnshroao9ds5q2e1f0.apps.googleusercontent.com"
            )
            .build()

        googleSignInClient = GoogleSignIn.getClient(this, gso)

        val signInLauncher =
            registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
                val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
                handleSignInResult(task)
            }

        setContent {
            EmailCategorizerTheme {
                if (accessToken != null) {
                    HomeScreen()
                } else {
                    Greeting(
                        name = "Android",
                        onSignInClick = { signInLauncher.launch(googleSignInClient.signInIntent) }
                    )
                }
            }
        }
    }

    private fun handleSignInResult(task: Task<GoogleSignInAccount>) {
        try {
            val account = task.getResult(ApiException::class.java)!!
            Log.d("MainActivity", "Signed in as ${account.email}")

            lifecycleScope.launch(Dispatchers.IO) {
                try {
                    val scope = "oauth2:https://www.googleapis.com/auth/gmail.readonly"
                    val token = account.account?.let {
                        GoogleAuthUtil.getToken(applicationContext, it, scope)
                    }
                    if (!token.isNullOrEmpty()) {
                        AuthManager.setToken(token)
                        launch(Dispatchers.Main) { accessToken = token }
                    } else {
                        Log.e("MainActivity", "Access token is null")
                    }

                } catch (e: Exception) {
                    Log.e("MainActivity", "Failed to get access token", e)
                }
            }

        } catch (e: ApiException) {
            Log.e("MainActivity", "Sign-In failed", e)
        }
    }
}
