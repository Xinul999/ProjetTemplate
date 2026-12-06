package com.julien.projetbutterfly.data.remote

import com.julien.projetbutterfly.data.model.ObservationRequest
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class ObservationApi(private val client: HttpClient) {

    // Crée une observation. Route protégée : le token est ajouté
    // automatiquement par defaultRequest (voir ApiClient.kt)
    suspend fun postObservation(idPapillon: Int, nombre: String, latlng: String) {
        val response = client.post("$BASE_URL/observation") {
            contentType(ContentType.Application.Json)
            setBody(ObservationRequest(idPapillon, nombre, latlng))
        }
        checkError(response)
    }
}
