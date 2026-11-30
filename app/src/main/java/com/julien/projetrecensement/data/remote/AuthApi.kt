package com.julien.projetrecensement.data.remote

import com.julien.projetrecensement.data.model.ApiError
import com.julien.projetrecensement.data.model.LoginRequest
import com.julien.projetrecensement.data.model.LoginResponse
import com.julien.projetrecensement.data.model.RegisterRequest
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.isSuccess

class AuthApi(private val client: HttpClient) {

    // Inscription : renvoie 201 si le compte est créé
    suspend fun register(name: String, email: String, password: String) {
        val response = client.post("$BASE_URL/auth/register") {
            contentType(ContentType.Application.Json)
            setBody(RegisterRequest(name, email, password))
        }
        checkError(response)
    }

    // Connexion : renvoie le token à utiliser dans les autres requêtes
    suspend fun login(email: String, password: String): LoginResponse {
        val response = client.post("$BASE_URL/auth/login") {
            contentType(ContentType.Application.Json)
            setBody(LoginRequest(email, password))
        }
        checkError(response)
        return response.body()
    }

    // Si le serveur répond avec une erreur (400, 401...), on lance une exception
    // avec le message renvoyé par l'API, pour pouvoir l'afficher à l'utilisateur
    private suspend fun checkError(response: HttpResponse) {
        if (!response.status.isSuccess()) {
            val message = try {
                response.body<ApiError>().error
            } catch (e: Exception) {
                "Erreur serveur (${response.status.value})"
            }
            throw Exception(message)
        }
    }
}
