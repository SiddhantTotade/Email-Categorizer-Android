package com.example.emailcategorizer

import android.util.Log
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.google.android.gms.auth.api.signin.*
import com.google.android.gms.common.api.ApiException
import com.example.emailcategorizer.ui.theme.EmailCategorizerTheme
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.tasks.Task
import com.google.android.gms.common.api.Scope


class MainActivity : ComponentActivity() {

    private lateinit var googleSignInClient: GoogleSignInClient

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            .requestScopes(
                Scope("https://www.googleapis.com/auth/gmail.readonly")
            )
            .requestServerAuthCode(
                "1024805648776-b9sj8orlpm2j1blnshroao9ds5q2e1f0.apps.googleusercontent.com"
            )
            .build()

        googleSignInClient = GoogleSignIn.getClient(this, gso)

        val signInLauncher =
            registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
                Log.d("MainActivity", "Google Sign-In returned: ${result.data}")
                val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
                handleSignInResult(task)
            }

        setContent {
            EmailCategorizerTheme {
                Greeting(
                    name = "Android",
                    onSignInClick = {
                        signInLauncher.launch(googleSignInClient.signInIntent)
                    }
                )
            }
        }
    }

    private fun handleSignInResult(completedTask: Task<GoogleSignInAccount>) {
        try {
            val account = completedTask.getResult(ApiException::class.java)
            account?.let {
                Log.d("MainActivity", "Signed In: ${it.email}") // You will see email in Logcat

                setContent {
                    EmailCategorizerTheme {
                        HomeScreen(context = this)
                    }
                }
            }
        } catch (e: ApiException) {
            Log.e("MainActivity", "Sign-In failed! Status code: ${e.statusCode}", e)
        } catch (e: Exception) {
            Log.e("MainActivity", "Unexpected error", e)
        }
    }
}

