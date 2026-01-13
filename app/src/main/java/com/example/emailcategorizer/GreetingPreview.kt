// GreetingPreview.kt
package com.example.emailcategorizer

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.emailcategorizer.ui.theme.EmailCategorizerTheme

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    EmailCategorizerTheme {
        Greeting("Android", onSignInClick = {})
    }
}
