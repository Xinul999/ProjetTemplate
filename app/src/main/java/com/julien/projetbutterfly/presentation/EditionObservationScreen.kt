package com.julien.projetbutterfly.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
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
fun EditionObservationScreen(
    releve: String,
    onTermine: () -> Unit,
    editionObservationViewModel: EditionObservationViewModel = koinViewModel(parameters = {
        parametersOf(
            releve
        )
    })
){
    Column(
        modifier = Modifier
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Modifier l'observation", style = MaterialTheme.typography.headlineMedium)

        // Photo et nom du papillon (affichés une fois chargés)
        editionObservationViewModel.papillon?.let { papillon ->
            AsyncImage(
                model = "$BASE_URL/${papillon.image}",
                contentDescription = papillon.nom,
                modifier = Modifier.fillMaxWidth()
            )
            Text(papillon.nom, style = MaterialTheme.typography.titleLarge)
        }
        editionObservationViewModel.observation?.let { obs ->
            Text("${obs.ville}, ${obs.pays}")
        }

        // --- Même formulaire que pour l'ajout ---
        OutlinedTextField(
            value = editionObservationViewModel.nombre,
            onValueChange = { editionObservationViewModel.nombre = it },
            label = { Text("Nombre d'individus") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        if (editionObservationViewModel.isSending) {
            CircularProgressIndicator()
        } else {
            Button(
                onClick = { editionObservationViewModel.enregistrer(onSuccess = onTermine) },
                enabled = editionObservationViewModel.observation != null,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Enregistrer")
            }
        }
        editionObservationViewModel.message?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }
    }
}
