package com.julien.projetbutterfly.data.session

import com.julien.projetbutterfly.data.remote.AuthApi


class TokenManager(
    private val authApi: AuthApi,
    private val sessionManager: SessionManager
) {

    suspend fun ensureValidToken() {
        val maintenant = System.currentTimeMillis() / 1000

        var expiration = sessionManager.expiresAt
        if (expiration > 10_000_000_000) expiration /= 1000

        val expire = sessionManager.token == null || maintenant > expiration - 60
        if (!expire) return

        val saved = sessionManager.getSavedCredentials()
            ?: throw Exception("Session expirée : reconnectez-vous")
        val response = authApi.login(saved.email, saved.password)
        sessionManager.token = response.token
        sessionManager.expiresAt = response.expires_at
    }
}