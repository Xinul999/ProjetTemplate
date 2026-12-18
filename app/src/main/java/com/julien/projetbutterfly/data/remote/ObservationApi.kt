package com.julien.projetbutterfly.data.remote

import com.julien.projetbutterfly.data.model.ListeResponse
import com.julien.projetbutterfly.data.model.MonObservation
import com.julien.projetbutterfly.data.model.Observation
import com.julien.projetbutterfly.data.model.ObservationRequest
import com.julien.projetbutterfly.data.model.Ville
import com.julien.projetbutterfly.data.session.TokenManager
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.appendPathSegments
import io.ktor.http.contentType

class ObservationApi(private val client: HttpClient, private val tokenManager: TokenManager) {

    // Crée une observation. Route protégée : le token est ajouté
    // automatiquement par defaultRequest (voir ApiClient.kt)
    suspend fun postObservation(idPapillon: Int, nombre: String, latlng: String) {
        tokenManager.ensureValidToken()
        val response = client.post("$BASE_URL/observation") {
            contentType(ContentType.Application.Json)
            setBody(ObservationRequest(idPapillon, nombre, latlng))
        }
        checkError(response)
    }

    suspend fun getVilles(): List<Ville> {
        val response = client.get("$BASE_URL/liste-villes")
        checkError(response)
        return response.body<ListeResponse<Ville>>().liste
    }

    // Observations d'un pays. appendPathSegments encode le nom dans l'URL
    // (espaces, accents, apostrophes : "Côte d'Ivoire" -> "C%C3%B4te%20d'Ivoire")
    suspend fun getObservationsParPays(pays: String): List<Observation> {
        val response = client.get(BASE_URL) {
            url { appendPathSegments("liste-par-pays", pays) }
        }
        checkError(response)
        return response.body<ListeResponse<Observation>>().liste
    }

    suspend fun getObservationsParVille(ville: String): List<Observation> {
        val response = client.get(BASE_URL) {
            url { appendPathSegments("liste-par-ville", ville) }
        }
        checkError(response)
        return response.body<ListeResponse<Observation>>().liste
    }

    suspend fun getMesObservations(): List<MonObservation> {
        tokenManager.ensureValidToken()
        val response = client.get("$BASE_URL/mes-observations")
        checkError(response)
        return response.body<ListeResponse<MonObservation>>().liste
    }

    suspend fun supprimerObservation(releve: String) {
        tokenManager.ensureValidToken()
        val response = client.delete("$BASE_URL/observation/$releve")
        checkError(response)
    }
    suspend fun modifierObservation(releve: String, idPapillon: Int, nombre: String, latlng: String) {
        tokenManager.ensureValidToken()
        val response = client.put("$BASE_URL/observation/$releve") {
            contentType(ContentType.Application.Json)
            setBody(ObservationRequest(idPapillon, nombre, latlng))
        }
        checkError(response)
    }
}

