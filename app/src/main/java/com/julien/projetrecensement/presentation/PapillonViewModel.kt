package com.julien.projetrecensement.presentation

import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel

import com.julien.projetrecensement.data.model.Papillon
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.julien.projetrecensement.data.remote.PapillonApi
import com.julien.projetrecensement.data.session.SessionManager
import kotlinx.coroutines.launch

class PapillonViewModel(
    private val papillonApi: PapillonApi,
    private val sessionManager: SessionManager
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
