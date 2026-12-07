package com.julien.projetbutterfly.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.julien.projetbutterfly.data.model.Ville
import com.julien.projetbutterfly.data.remote.ObservationApi

import kotlinx.coroutines.launch

class LieuViewModel(private val observationApi: ObservationApi) : ViewModel() {

    var villesParPays by mutableStateOf<Map<String, List<Ville>>>(emptyMap())
    var errorMessage by mutableStateOf<String?>(null)

    init {
        viewModelScope.launch {
            try {
                // groupBy : regroupe les villes qui ont le même pays
                villesParPays = observationApi.getVilles().groupBy { it.pays }
            } catch (e: Exception) {
                errorMessage = e.message ?: "Erreur de chargement"
            }
        }
    }
}
