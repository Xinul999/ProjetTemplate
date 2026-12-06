package com.julien.projetbutterfly.data.model

import kotlinx.serialization.Serializable

// Corps envoyé à POST /observation
// ex : { "idPapillon": 1, "nombre": "4", "latlng": "49.9216387,2.4562476" }
// Attention : "nombre" est une chaîne de caractères dans l'API, pas un entier
@Serializable
data class ObservationRequest(
    val idPapillon: Int,
    val nombre: String,
    val latlng: String
)
