package com.example.badminton.referee

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import com.example.badminton.referee.ui.screens.MatchListScreen
import com.example.badminton.referee.ui.screens.ScoringScreen
import com.example.badminton.referee.viewmodel.MatchViewModel
import com.example.badminton.shared.firebase.FirestoreService

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var selectedMatchId by remember { mutableStateOf<String?>(null) }

            MaterialTheme {
                Surface {
                    if (selectedMatchId == null) {
                        MatchListScreen(onMatchSelected = { selectedMatchId = it })
                    } else {
                        val viewModel = MatchViewModel(FirestoreService(), selectedMatchId!!)
                        ScoringScreen(viewModel)
                    }
                }
            }
        }
    }
}
