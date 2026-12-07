package com.julien.projetbutterfly.data.model;

import kotlinx.serialization.Serializable;

@Serializable
data class ListeResponse<T>(
        val liste: List<T>
)