package com.julien.projetbutterfly.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julien.projetbutterfly.data.model.MonObservation
import com.julien.projetbutterfly.data.model.Papillon
import com.julien.projetbutterfly.data.remote.ObservationApi
import com.julien.projetbutterfly.data.remote.PapillonApi
import kotlinx.coroutines.launch

class MonObservationViewModel(
    private val observationApi: ObservationApi,
    private val papillonApi: PapillonApi
): ViewModel() {
    var monObservation by mutableStateOf<List<MonObservation>>(emptyList())
    var papillonsById by mutableStateOf<Map<String, Papillon>>(emptyMap())
    var isLoading by mutableStateOf(true)
    var errorMessage by mutableStateOf<String?>(null)
    init {
        viewModelScope.launch {
            try {
                monObservation = observationApi.getMesObservations()
                papillonsById = papillonApi.getPapillons()
                    .associateBy{ it.id.toString() }
            }catch (e: Exception){
                errorMessage = e.message ?: "Erreur de chargement"
            }
            isLoading = false
        }
    }
    fun supprimerObservation(releve: String) {
        viewModelScope.launch {
            try {
                observationApi.supprimerObservation(releve)
                monObservation = monObservation.filter { it.releve != releve }
            } catch (e: Exception) {
                errorMessage = e.message ?: "Erreur de suppression"
            }
        }
    }
}