package com.julien.projetbutterfly.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.julien.projetbutterfly.data.model.Observation
import com.julien.projetbutterfly.data.remote.ObservationApi
import com.julien.projetbutterfly.data.remote.PapillonApi
import kotlinx.coroutines.launch

class ObservationsViewModel(
    type: String,
    nom: String,
    private val observationApi: ObservationApi,
    private val papillonApi: PapillonApi
) : ViewModel() {

    val titre = nom
    var observations by mutableStateOf<List<Observation>>(emptyList())
    var nomsPapillons by mutableStateOf<Map<String, String>>(emptyMap())
    var isLoading by mutableStateOf(true)
    var errorMessage by mutableStateOf<String?>(null)

    init {
        viewModelScope.launch {
            try {
                observations = if (type == "ville") {
                    observationApi.getObservationsParVille(nom)
                } else {
                    observationApi.getObservationsParPays(nom)
                }
                nomsPapillons = papillonApi.getPapillons()
                    .associate { it.id.toString() to it.nom }
            } catch (e: Exception) {
                errorMessage = e.message ?: "Erreur de chargement"
            }
            isLoading = false
        }
    }
}
