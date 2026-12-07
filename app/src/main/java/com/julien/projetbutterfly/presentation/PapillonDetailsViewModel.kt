package com.julien.projetbutterfly.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.julien.projetbutterfly.data.location.LocationProvider
import com.julien.projetbutterfly.data.model.Papillon
import com.julien.projetbutterfly.data.remote.ObservationApi
import com.julien.projetbutterfly.data.remote.PapillonApi
import kotlinx.coroutines.launch

class PapillonDetailsViewModel(
    private val papillonId: Int,
    private val papillonApi: PapillonApi,
    private val locationProvider: LocationProvider,
    private val observationApi: ObservationApi
): ViewModel() {
    var papillon by mutableStateOf<Papillon?>(null)
    var nombre by mutableStateOf("1")
    var isSending by mutableStateOf(false)
    var message by mutableStateOf<String?>(null)
    init {
        viewModelScope.launch {
            papillon = papillonApi.getDetailsPapillon(papillonId)
        }
    }

    // Appelée par l'écran une fois la permission de localisation accordée
    fun sendObservation() {
        viewModelScope.launch {
            isSending = true
            message = null
            try {
                // 1. Récupérer la position GPS
                val latlng = locationProvider.getCurrentLatLng()
                if (latlng == null) {
                    message = "Position introuvable : activez la localisation"
                } else {
                    // 2. Envoyer l'observation au serveur
                    observationApi.postObservation(papillonId, nombre, latlng)
                    message = "Observation ajoutée ($latlng)"
                }
            } catch (e: Exception) {
                message = e.message ?: "Erreur lors de l'envoi"
            }
            isSending = false
        }
    }

    // Appelée si l'utilisateur refuse la permission
    fun onPermissionDenied() {
        message = "La localisation est nécessaire pour poster une observation"
    }
}