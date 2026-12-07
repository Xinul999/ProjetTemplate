package com.julien.projetbutterfly.presentation

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.julien.projetbutterfly.data.remote.BASE_URL
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf


@Composable
fun PapillonDetailsScreen(
    papillonId: Int,
    papillonDetailsViewModel: PapillonDetailsViewModel = koinViewModel(parameters = {
        parametersOf(
            papillonId
        )
    })
) {
    // Fenêtre système "Autoriser l'accès à la position ?"
    // Le résultat arrive dans le bloc : une map permission -> accordée ou non
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        if (result.values.any { it }) {
            papillonDetailsViewModel.sendObservation()
        } else {
            papillonDetailsViewModel.onPermissionDenied()
        }
    }

    val papillonDetail = papillonDetailsViewModel.papillon ?: return
    Column(
        modifier = Modifier
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        AsyncImage(
            model = "$BASE_URL/${papillonDetail.image}",
            contentDescription = papillonDetail.nom,
            modifier = Modifier.fillMaxWidth()
        )
        Text(papillonDetail.nom, style = MaterialTheme.typography.headlineMedium)
        Text(papillonDetail.texte)

        // --- Formulaire d'observation ---
        Text("Vous avez vu ce papillon ?", style = MaterialTheme.typography.titleMedium)
        OutlinedTextField(
            value = papillonDetailsViewModel.nombre,
            onValueChange = { papillonDetailsViewModel.nombre = it },
            label = { Text("Nombre d'individus") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        if (papillonDetailsViewModel.isSending) {
            CircularProgressIndicator()
        } else {
            Button(
                onClick = {
                    // On demande la permission ; si elle est déjà accordée,
                    // Android répond oui tout de suite sans rien afficher
                    permissionLauncher.launch(
                        arrayOf(
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                        )
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("J'ai vu ce papillon")
            }
        }
        papillonDetailsViewModel.message?.let { Text(it) }
    }
}
