package mx.edu.utng.scv.security01.models

import android.provider.ContactsContract

data class LoginRequest(
    val email: String,
    val password: String
)
