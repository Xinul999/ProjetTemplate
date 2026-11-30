package com.julien.projetrecensement.data.model

import kotlinx.serialization.Serializable

// Corps envoyé à POST /auth/register
@Serializable
data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String
)

// Corps envoyé à POST /auth/login
@Serializable
data class LoginRequest(
    val email: String,
    val password: String
)

// Réponse de POST /auth/login : { "token": "...", "expires_at": 123456 }
@Serializable
data class LoginResponse(
    val token: String,
    val expires_at: Long
)

// En cas d'erreur, l'API renvoie : { "error": "message" }
@Serializable
data class ApiError(
    val error: String
)
