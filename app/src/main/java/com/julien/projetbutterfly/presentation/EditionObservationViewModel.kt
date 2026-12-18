package com.julien.projetbutterfly.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.julien.projetbutterfly.data.model.MonObservation
import com.julien.projetbutterfly.data.model.Papillon
import com.julien.projetbutterfly.data.remote.ObservationApi
import com.julien.projetbutterfly.data.remote.PapillonApi
import kotlinx.coroutines.launch

class EditionObservationViewModel(
    private val releve: String,
    private val observationApi: ObservationApi,
    private val papillonApi: PapillonApi
) : ViewModel() {
    var observation by mutableStateOf<MonObservation?>(null)
    var papillon by mutableStateOf<Papillon?>(null)
    var nombre by mutableStateOf("1")
    var isSending by mutableStateOf(false)
    var message by mutableStateOf<String?>(null)

    init {
        viewModelScope.launch {
            try {
                // Il n'y a pas de route pour une seule observation :
                // on la retrouve dans "mes observations"
                observation = observationApi.getMesObservations()
                    .find { it.releve == releve }
                observation?.let { obs ->
                    papillon = papillonApi.getDetailsPapillon(obs.idPapillon.toInt())
                }
            } catch (e: Exception) {
                message = e.message ?: "Erreur de chargement"
            }
        }
    }

    fun enregistrer(onSuccess: () -> Unit) {
        val obs = observation ?: return
        viewModelScope.launch {
            isSending = true
            message = null
            try {
                observationApi.modifierObservation(releve, obs.idPapillon.toInt(), nombre, obs.latLng)
                onSuccess()
            } catch (e: Exception) {
                message = e.message ?: "Erreur lors de la modification"
            }
            isSending = false
        }
    }
}