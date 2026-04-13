package com.example.badminton.referee.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.badminton.shared.firebase.FirestoreService
import com.example.badminton.shared.logic.BadmintonRules
import com.example.badminton.shared.models.Match
import com.example.badminton.shared.models.SetScore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MatchViewModel(private val firestoreService: FirestoreService, private val matchId: String) : ViewModel() {
    private val _match = MutableStateFlow<Match?>(null)
    val match: StateFlow<Match?> = _match

    private var history = mutableListOf<Match>()

    init {
        firestoreService.listenToMatch(matchId) { updatedMatch ->
            _match.value = updatedMatch
        }
    }

    fun incrementScore(playerIndex: Int) {
        val currentMatch = _match.value ?: return
        if (currentMatch.status == "COMPLETED") return

        // Save history for undo
        history.add(currentMatch.copy(sets = currentMatch.sets.map { it.copy() }))

        val updatedSets = currentMatch.sets.toMutableList()
        val currentSetIndex = currentMatch.currentSet
        val currentSet = updatedSets[currentSetIndex]

        val newSet = if (playerIndex == 0) {
            currentSet.copy(scoreA = currentSet.scoreA + 1)
        } else {
            currentSet.copy(scoreB = currentSet.scoreB + 1)
        }
        updatedSets[currentSetIndex] = newSet

        var nextSetIndex = currentSetIndex
        var status = "ONGOING"

        if (BadmintonRules.isSetOver(newSet.scoreA, newSet.scoreB)) {
            if (BadmintonRules.isMatchOver(updatedSets)) {
                status = "COMPLETED"
            } else if (currentSetIndex < 2) {
                nextSetIndex++
            }
        }

        viewModelScope.launch {
            firestoreService.updateMatch(currentMatch.copy(
                sets = updatedSets,
                currentSet = nextSetIndex,
                status = status
            ))
        }
    }

    fun undo() {
        if (history.isNotEmpty()) {
            val previousMatch = history.removeAt(history.size - 1)
            viewModelScope.launch {
                firestoreService.updateMatch(previousMatch)
            }
        }
    }

    fun resetMatch() {
        val currentMatch = _match.value ?: return
        viewModelScope.launch {
            firestoreService.updateMatch(currentMatch.copy(
                sets = listOf(SetScore(), SetScore(), SetScore()),
                currentSet = 0,
                status = "PENDING"
            ))
        }
    }
}
