package com.julien.projetrecensement

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.julien.projetrecensement.navigation.AppNavigation
import com.julien.projetrecensement.ui.theme.ProjetTemplateTheme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Un seul theme dans android
            ProjetTemplateTheme {
                // Surface : peint le fond de tout l'écran avec la couleur du thème
                // (blanc en mode clair, noir en mode sombre)
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}



