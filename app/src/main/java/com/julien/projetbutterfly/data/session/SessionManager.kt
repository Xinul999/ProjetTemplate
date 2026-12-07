package com.julien.projetbutterfly.data.session

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

// Fichier DataStore "session" stocké sur le téléphone (persiste après fermeture de l'appli)
private val Context.dataStore by preferencesDataStore(name = "session")

data class SavedCredentials(val email: String, val password: String)

class SessionManager(private val context: Context) {

    // Le token est gardé en mémoire : il n'est valable que 30 minutes,
    // donc inutile de le sauvegarder. On se reconnecte à chaque lancement.
    var token: String? = null
    var expiresAt: Long = 0
    private val emailKey = stringPreferencesKey("email")
    private val passwordKey = stringPreferencesKey("password")
    private val lastLoginKey = longPreferencesKey("last_login")

    // Sauvegarde des identifiants + date de dernière connexion
    // (projet pédagogique : en production on chiffrerait le mot de passe)
    suspend fun saveCredentials(email: String, password: String) {
        context.dataStore.edit { prefs ->
            prefs[emailKey] = email
            prefs[passwordKey] = password
            prefs[lastLoginKey] = System.currentTimeMillis()
        }
    }

    // Renvoie les identifiants sauvegardés, ou null s'il n'y en a pas
    suspend fun getSavedCredentials(): SavedCredentials? {
        val prefs = context.dataStore.data.first()
        val email = prefs[emailKey] ?: return null
        val password = prefs[passwordKey] ?: return null
        return SavedCredentials(email, password)
    }

    // Date de dernière connexion (en millisecondes), ou null
    suspend fun getLastLogin(): Long? {
        return context.dataStore.data.first()[lastLoginKey]
    }

    // Déconnexion : on oublie le token et les identifiants
    suspend fun logout() {
        token = null
        expiresAt = 0
        context.dataStore.edit { it.clear() }
    }
}
