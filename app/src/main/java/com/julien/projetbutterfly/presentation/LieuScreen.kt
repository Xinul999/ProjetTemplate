package com.julien.projetbutterfly.presentation


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun LieuScreen(
    onPaysClick: (String) -> Unit,
    onVilleClick: (String) -> Unit,
    viewModel: LieuViewModel = koinViewModel()
) {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Text("Observations par lieu", style = MaterialTheme.typography.headlineMedium)
            viewModel.errorMessage?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        }
        for ((pays, villes) in viewModel.villesParPays) {
            item {
                ListItem(
                    modifier = Modifier.clickable { onPaysClick(pays) },
                    headlineContent = { Text(pays, fontWeight = FontWeight.Bold) },
                    supportingContent = { Text("Tout le pays") }
                )
            }
            items(villes) { ville ->
                ListItem(
                    modifier = Modifier
                        .clickable { onVilleClick(ville.ville) }
                        .padding(start = 24.dp),
                    headlineContent = { Text(ville.ville) }
                )
            }
        }
    }
}
