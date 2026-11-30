package com.julien.projetrecensement.data.remote

import com.julien.projetrecensement.data.session.SessionManager
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

fun createHttpClient(sessionManager: SessionManager): HttpClient = HttpClient(OkHttp) {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
    // Exécuté avant CHAQUE requête : si on est connecté, on ajoute le header
    // "Authorization: Bearer <token>" demandé par l'API
    defaultRequest {
        sessionManager.token?.let { header(HttpHeaders.Authorization, "Bearer $it") }
    }
}
