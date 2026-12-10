package com.julien.projetbutterfly.data.model

import kotlinx.serialization.Serializable
@Serializable
data class ObservationRequest(
    val idPapillon: Int,
    val nombre: String,
    val latlng: String
)
