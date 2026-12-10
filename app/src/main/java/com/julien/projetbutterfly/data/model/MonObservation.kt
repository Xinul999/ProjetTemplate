package com.julien.projetbutterfly.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MonObservation(
    @SerialName("Releve") val releve: String,
    @SerialName("butterflyId") val idPapillon: String,
    @SerialName("coordinates") val latLng: String,
    @SerialName("City") val ville: String,
    @SerialName("Country") val pays: String,
    @SerialName("Timestamp") val timestamp: String
)