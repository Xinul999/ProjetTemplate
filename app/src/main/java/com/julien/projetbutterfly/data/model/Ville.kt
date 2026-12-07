package com.julien.projetbutterfly.data.model;

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Ville(
    @SerialName("City") val ville: String,
    @SerialName("Country") val pays: String
)