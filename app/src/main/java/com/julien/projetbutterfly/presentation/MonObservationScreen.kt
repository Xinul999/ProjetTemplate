package com.julien.projetbutterfly.presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.julien.projetbutterfly.data.remote.BASE_URL
import org.koin.androidx.compose.koinViewModel

@Composable
fun MonObservationScreen(
    viewModel: MonObservationViewModel = koinViewModel()
){
    LazyColumn(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {
        item {
            Text("Mes Observations ",  style = MaterialTheme.typography.headlineMedium)
            if (viewModel.isLoading) CircularProgressIndicator()
            viewModel.errorMessage?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        }
        items(viewModel.monObservation, key = { it.releve }) { monObservation ->
            val papillon = viewModel.papillonsById[monObservation.idPapillon]
            val nom = papillon?.nom ?: "Papillon n°${monObservation.idPapillon}"

            ListItem(
               leadingContent = {
                   AsyncImage(
                       model = "$BASE_URL/${papillon?.image}",
                       contentDescription = nom,
                       modifier = Modifier.size(64.dp)
                   )
               },
               headlineContent = { Text(nom, style = MaterialTheme.typography.headlineMedium) },
               supportingContent = { Text("${monObservation.ville}, ${monObservation.pays}") },
            )
        }
    }
}