package com.example.emailcategorizer.auth


object AuthManager {

    private var accessToken: String? = null

    fun setToken(token: String) {
        accessToken = token
    }

    fun getToken(): String? = accessToken

    fun isLoggedIn(): Boolean = accessToken != null

    fun clear() {
        accessToken = null
    }
}
