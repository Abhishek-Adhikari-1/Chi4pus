package com.chi4pus.viewmodel


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel


class AuthViewModel : ViewModel() {
    var isLoggedIn by mutableStateOf(false)
        private set

    fun onLoginSuccess() {
        isLoggedIn = true
    }

    companion object {
        fun isValidEmail(email: String): Boolean {
            return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
        }
    }
}

