package com.julien.projetbutterfly.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import org.koin.compose.viewmodel.koinViewModel

// Transforme "49.92,2.45" en LatLng(49.92, 2.45), ou null si le format est invalide
fun parseLatLng(texte: String): LatLng? {
    val morceaux = texte.split(",")
    if (morceaux.size != 2) return null
    val lat = morceaux[0].trim().toDoubleOrNull() ?: return null
    val lng = morceaux[1].trim().toDoubleOrNull() ?: return null
    return LatLng(lat, lng)
}

@Composable
fun MapScreen(viewModel: MapViewModel = koinViewModel()) {
    // Position de départ de la caméra : centrée sur la France, vue large
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(LatLng(46.6, 2.4), 4f)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState
        ) {
            // Un marqueur par observation
            for (observation in viewModel.observations) {
                val position = parseLatLng(observation.latLng) ?: continue
                Marker(
                    state = MarkerState(position = position),
                    title = "Papillon n°${observation.idPapillon} : ${observation.nombre} individu(s)",
                    snippet = "${observation.ville}, ${observation.pays}"
                )
            }
        }

        if (viewModel.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
        viewModel.errorMessage?.let {
            Text(
                it,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.align(Alignment.TopCenter)
            )
        }
    }
}
