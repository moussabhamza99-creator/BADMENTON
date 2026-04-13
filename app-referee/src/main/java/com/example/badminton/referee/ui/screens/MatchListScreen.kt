package com.example.badminton.referee.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.badminton.shared.models.Match
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

@Composable
fun MatchListScreen(onMatchSelected: (String) -> Unit) {
    var matches by remember { mutableStateOf<List<Match>>(emptyList()) }

    LaunchedEffect(Unit) {
        Firebase.firestore.collection("matches")
            .whereEqualTo("status", "PENDING")
            .addSnapshotListener { snapshot, _ ->
                matches = snapshot?.toObjects(Match::class.java) ?: emptyList()
            }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Matchs Assignés", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn {
            items(matches) { match ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { onMatchSelected(match.id) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("${match.playerA} vs ${match.playerB}", style = MaterialTheme.typography.titleLarge)
                        Text("Terrain ${match.court} - ${match.round}")
                    }
                }
            }
        }
    }
}
