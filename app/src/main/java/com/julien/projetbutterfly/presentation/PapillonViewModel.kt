package com.julien.projetbutterfly.presentation

import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel

import com.julien.projetbutterfly.data.model.Papillon
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.julien.projetbutterfly.data.location.LocationProvider
import com.julien.projetbutterfly.data.remote.ObservationApi
import com.julien.projetbutterfly.data.remote.PapillonApi
import com.julien.projetbutterfly.data.session.SessionManager
import kotlinx.coroutines.launch

class PapillonViewModel(
    private val papillonApi: PapillonApi,
    private val sessionManager: SessionManager,
    private val locationProvider: LocationProvider,
    private val observationApi: ObservationApi
): ViewModel() {
    // Observable notify view
    var papillions: List<Papillon> by mutableStateOf(emptyList<Papillon>())

    // coroutine => asynchronisme
    init {
        viewModelScope.launch {
            papillions = papillonApi.getPapillons()
        }
    }

    // Efface le token et les identifiants sauvegardés, puis prévient l'écran
    fun logout(onDone: () -> Unit) {
        viewModelScope.launch {
            sessionManager.logout()
            onDone()
        }
    }
}
