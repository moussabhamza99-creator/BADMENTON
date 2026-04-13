package com.example.badminton.referee.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.badminton.referee.viewmodel.MatchViewModel

@Composable
fun ScoringScreen(viewModel: MatchViewModel) {
    val match by viewModel.match.collectAsState()

    if (match == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    val currentMatch = match!!
    val currentSet = currentMatch.sets[currentMatch.currentSet]

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Match Info
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = "Terrain ${currentMatch.court} - ${currentMatch.round}", style = MaterialTheme.typography.titleMedium)
            Text(text = "Set ${currentMatch.currentSet + 1}", fontWeight = FontWeight.Bold)
        }

        // Score Display
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            PlayerScoreColumn(
                name = currentMatch.playerA,
                score = currentSet.scoreA,
                onIncrement = { viewModel.incrementScore(0) }
            )
            Text(text = "-", fontSize = 48.sp)
            PlayerScoreColumn(
                name = currentMatch.playerB,
                score = currentSet.scoreB,
                onIncrement = { viewModel.incrementScore(1) }
            )
        }

        // Sets summary
        Row {
            currentMatch.sets.forEachIndexed { index, setScore ->
                Text(
                    text = "${setScore.scoreA}-${setScore.scoreB}",
                    modifier = Modifier.padding(8.dp),
                    color = if (index == currentMatch.currentSet) MaterialTheme.colorScheme.primary else Color.Gray
                )
            }
        }

        // Controls
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Button(onClick = { viewModel.undo() }) { Text("Undo") }
            Button(onClick = { viewModel.resetMatch() }, colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)) {
                Text("Reset")
            }
        }
    }
}

@Composable
fun PlayerScoreColumn(name: String, score: Int, onIncrement: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = name, style = MaterialTheme.typography.headlineSmall)
        Surface(
            onClick = onIncrement,
            modifier = Modifier.size(150.dp).padding(8.dp),
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.primaryContainer
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(text = score.toString(), fontSize = 72.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
