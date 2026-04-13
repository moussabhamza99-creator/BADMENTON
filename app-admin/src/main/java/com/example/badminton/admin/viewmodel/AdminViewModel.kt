package com.example.badminton.admin.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.badminton.shared.firebase.FirestoreService
import com.example.badminton.shared.models.Match
import com.example.badminton.shared.models.SetScore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.UUID

class AdminViewModel(private val firestoreService: FirestoreService) : ViewModel() {
    private val _matches = MutableStateFlow<List<Match>>(emptyList())
    val matches: StateFlow<List<Match>> = _matches

    init {
        Firebase.firestore.collection("matches").addSnapshotListener { snapshot, _ ->
            val matchList = snapshot?.toObjects(Match::class.java) ?: emptyList()
            _matches.value = matchList
        }
    }

    fun createMatch(playerA: String, playerB: String, court: String, round: String) {
        val newMatch = Match(
            id = UUID.randomUUID().toString(),
            playerA = playerA,
            playerB = playerB,
            court = court,
            round = round,
            sets = listOf(SetScore(), SetScore(), SetScore()),
            status = "PENDING"
        )
        viewModelScope.launch {
            firestoreService.updateMatch(newMatch)
        }
    }
}
