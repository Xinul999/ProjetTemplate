package com.julien.projetbutterfly.data.remote


import com.julien.projetbutterfly.data.model.ApiError
import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import io.ktor.http.isSuccess

// Si le serveur répond avec une erreur (400, 401...), on lance une exception
// avec le message renvoyé par l'API, pour pouvoir l'afficher à l'utilisateur.
// Partagé par AuthApi et ObservationApi.
suspend fun checkError(response: HttpResponse) {
    if (!response.status.isSuccess()) {
        val message = try {
            response.body<ApiError>().error
        } catch (e: Exception) {
            "Erreur serveur (${response.status.value})"
        }
        throw Exception(message)
    }
}
