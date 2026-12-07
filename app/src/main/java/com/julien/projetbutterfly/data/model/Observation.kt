package com.julien.projetbutterfly.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Observation(
    @SerialName("idData") val id: String,
    @SerialName("TypePapillon") val idPapillon: String,
    @SerialName("Compte") val nombre: String,
    @SerialName("LatLng") val latLng: String,
    @SerialName("City") val ville: String,
    @SerialName("Country") val pays: String
)