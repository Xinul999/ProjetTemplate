package com.julien.projetbutterfly.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.julien.projetbutterfly.data.model.Coordonnee
import com.julien.projetbutterfly.data.remote.BASE_URL
import org.koin.androidx.compose.koinViewModel
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@Composable
fun MonObservationScreen(
    viewModel: MonObservationViewModel = koinViewModel(),
    onEditer: (String) -> Unit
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
            val date = parseTimeStamp(monObservation.timestamp)
            val coord = coordonneeGps(monObservation.latLng)
            ListItem(
               leadingContent = {
                   AsyncImage(
                       model = "$BASE_URL/${papillon?.image}",
                       contentDescription = nom,
                       modifier = Modifier.size(128.dp)
                   )
               },
               headlineContent = { Text(nom, style = MaterialTheme.typography.headlineMedium) },
               supportingContent = {
                   Column {
                       Text("Pays :  ${monObservation.pays}")
                       Text("Ville : ${monObservation.ville}")
                       Text("Date : $date")
                       Text("Lat : ${coord?.latitude}")
                       Text("Long ${coord?.longitude}")
                   }

               }
            )
            Row(
                modifier = Modifier.padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ){
                Button(
                    onClick = { onEditer(monObservation.releve) }

                ) {
                    Text("Edition")
                }
                Button(
                    onClick = { viewModel.supprimerObservation(monObservation.releve) }
                ) {
                    Text("Supprimer")
                }
            }
        }
    }
}
fun parseTimeStamp(time: String): String {
    // https://www.epochconverter.com/programming/
    val timestamp = time.toLong()
    val patternDate = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    val toDate = Instant.ofEpochSecond(timestamp)
    return toDate.atZone(ZoneId.of("UTC")).format(patternDate)
}

fun coordonneeGps(coordonnee: String): Coordonnee? {
    val gps = coordonnee.split(",")
    val lat = gps.getOrNull(0)?.toDouble()
    val long = gps.getOrNull(1)?.toDouble()
    if (lat == null || long == null) {
        return null
    }
    return Coordonnee(lat, long)
}
