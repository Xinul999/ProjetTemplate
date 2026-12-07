package com.julien.projetbutterfly.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PapillonScreen(
    papillonViewModel: PapillonViewModel = koinViewModel(),
    onMapClick: () -> Unit,
    onPapillonClick: (Int) -> (Unit),
    onLoggedOut: () -> Unit
){
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)
    ) {
        Button(onClick = onMapClick, modifier = Modifier.fillMaxWidth()) {
            Text("Carte")
        }
        TextButton(onClick = { papillonViewModel.logout(onLoggedOut) }) {
            Text("Se déconnecter")
        }
        LazyColumn {
            items(papillonViewModel.papillions, key = {it.id} ){ papillon->
                ListItem(
                    modifier = Modifier.clickable{onPapillonClick(papillon.id)},
                    // Titre : nom du papillon / sous-titre : début de la description
                    headlineContent = { Text(papillon.nom) },
                    supportingContent = {
                        Text(papillon.texte, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    }
                )
            }
        }
    }
}
