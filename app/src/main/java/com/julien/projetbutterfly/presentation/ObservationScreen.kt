package com.julien.projetbutterfly.presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun ObservationsScreen(
    type: String,
    nom: String,
    viewModel: ObservationsViewModel = koinViewModel(parameters = { parametersOf(type, nom) })
) {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Text("Observations : ${viewModel.titre}", style = MaterialTheme.typography.headlineMedium)
            if (viewModel.isLoading) CircularProgressIndicator()
            viewModel.errorMessage?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        }
        items(viewModel.observations, key = { it.id }) { observation ->
            // Nom du papillon si on le connaît, sinon son numéro
            val nom = viewModel.nomsPapillons[observation.idPapillon]
                ?: "Papillon n°${observation.idPapillon}"
            ListItem(
                headlineContent = { Text("$nom : ${observation.nombre} individu(s)") },
                supportingContent = { Text("${observation.ville}, ${observation.pays}") }
            )
        }
    }
}
