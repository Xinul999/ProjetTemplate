package com.julien.projetbutterfly.presentation;

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.julien.projetbutterfly.data.model.Observation
import com.julien.projetbutterfly.data.remote.ObservationApi
import kotlinx.coroutines.launch

class MapViewModel(private val observationApi: ObservationApi) : ViewModel() {

    var observations by mutableStateOf<List<Observation>>(emptyList())
    var isLoading by mutableStateOf(true)
    var errorMessage by mutableStateOf<String?>(null)

    init {
        // L'API n'a pas de route "toutes les observations" : on récupère
        // la liste des pays, puis les observations de chaque pays
        viewModelScope.launch {
            try {
                val pays = observationApi.getVilles()
                    .map { it.pays }
                    .distinct()   // un pays peut apparaître pour plusieurs villes
                val resultat = mutableListOf<Observation>()
                for (p in pays) {
                    resultat += observationApi.getObservationsParPays(p)
                }
                observations = resultat
            } catch (e: Exception) {
                errorMessage = e.message ?: "Erreur de chargement"
            }
            isLoading = false
        }
    }
}
