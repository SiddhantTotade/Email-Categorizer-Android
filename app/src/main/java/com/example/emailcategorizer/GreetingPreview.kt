package com.example.emailcategorizer
import com.example.emailcategorizer.ui.theme.EmailCategorizerTheme

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    EmailCategorizerTheme {
        Greeting("Android", onSignInClick = {})
    }
}