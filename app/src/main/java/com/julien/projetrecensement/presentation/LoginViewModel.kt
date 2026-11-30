package com.julien.projetrecensement.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.julien.projetrecensement.data.remote.AuthApi
import com.julien.projetrecensement.data.session.SessionManager
import kotlinx.coroutines.launch
import java.text.DateFormat
import java.util.Date

class LoginViewModel(
    private val authApi: AuthApi,
    private val sessionManager: SessionManager
) : ViewModel() {

    // État de l'écran (observé par LoginScreen)
    var name by mutableStateOf("")
    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var isRegisterMode by mutableStateOf(false)   // false = connexion, true = inscription
    var isLoading by mutableStateOf(false)
    var errorMessage by mutableStateOf<String?>(null)
    var lastLogin by mutableStateOf<String?>(null)
    var isLoggedIn by mutableStateOf(false)       // passe à true => on navigue vers la liste

    init {
        // Au lancement : si des identifiants sont sauvegardés, connexion automatique
        viewModelScope.launch {
            sessionManager.getLastLogin()?.let {
                lastLogin = DateFormat.getDateTimeInstance().format(Date(it))
            }
            val saved = sessionManager.getSavedCredentials()
            if (saved != null) {
                email = saved.email
                password = saved.password
                login()
            }
        }
    }

    fun toggleMode() {
        isRegisterMode = !isRegisterMode
        errorMessage = null
    }

    // Bouton principal : inscription puis connexion, ou connexion seule
    fun submit() {
        viewModelScope.launch {
            if (isRegisterMode) {
                isLoading = true
                try {
                    authApi.register(name, email, password)
                } catch (e: Exception) {
                    errorMessage = e.message
                    isLoading = false
                    return@launch
                }
            }
            login()
        }
    }

    private suspend fun login() {
        isLoading = true
        errorMessage = null
        try {
            val response = authApi.login(email, password)
            sessionManager.token = response.token
            sessionManager.saveCredentials(email, password)
            isLoggedIn = true
        } catch (e: Exception) {
            errorMessage = e.message ?: "Erreur de connexion"
        }
        isLoading = false
    }
}
