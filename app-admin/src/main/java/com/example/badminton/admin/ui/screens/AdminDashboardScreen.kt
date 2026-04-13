package com.example.badminton.admin.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.badminton.admin.viewmodel.AdminViewModel
import com.example.badminton.shared.models.Match

@Composable
fun AdminDashboardScreen(viewModel: AdminViewModel) {
    val matches by viewModel.matches.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Text("+")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            Text(
                text = "Dashboard Administrateur",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(16.dp)
            )

            LazyColumn {
                items(matches) { match ->
                    MatchItem(match)
                }
            }
        }
    }

    if (showAddDialog) {
        AddMatchDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { pA, pB, court, round ->
                viewModel.createMatch(pA, pB, court, round)
                showAddDialog = false
            }
        )
    }
}

@Composable
fun MatchItem(match: Match) {
    Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = "${match.playerA} vs ${match.playerB}", style = MaterialTheme.typography.titleLarge)
                Text(text = match.status, color = MaterialTheme.colorScheme.secondary)
            }
            Text(text = "Terrain: ${match.court} | ${match.round}")

            val currentSet = match.sets[match.currentSet]
            Text(
                text = "Score Live: ${currentSet.scoreA} - ${currentSet.scoreB}",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun AddMatchDialog(onDismiss: () -> Unit, onConfirm: (String, String, String, String) -> Unit) {
    var pA by remember { mutableStateOf("") }
    var pB by remember { mutableStateOf("") }
    var court by remember { mutableStateOf("") }
    var round by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Nouveau Match") },
        text = {
            Column {
                TextField(value = pA, onValueChange = { pA = it }, label = { Text("Joueur A") })
                TextField(value = pB, onValueChange = { pB = it }, label = { Text("Joueur B") })
                TextField(value = court, onValueChange = { court = it }, label = { Text("Terrain") })
                TextField(value = round, onValueChange = { round = it }, label = { Text("Tour") })
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(pA, pB, court, round) }) { Text("Créer") }
        }
    )
}
