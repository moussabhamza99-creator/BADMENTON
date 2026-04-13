package com.example.badminton.shared.firebase

import com.example.badminton.shared.models.Match
import com.example.badminton.shared.models.Tournament
import com.example.badminton.shared.models.User
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.tasks.await

class FirestoreService {
    private val db = Firebase.firestore

    // Users
    suspend fun saveUser(user: User) {
        db.collection("users").document(user.uid).set(user).await()
    }

    suspend fun getUser(uid: String): User? {
        return db.collection("users").document(uid).get().await().toObject(User::class.java)
    }

    // Tournaments
    suspend fun createTournament(tournament: Tournament) {
        db.collection("tournaments").document(tournament.id).set(tournament).await()
    }

    // Matches
    fun listenToMatch(matchId: String, onUpdate: (Match?) -> Unit) {
        db.collection("matches").document(matchId).addSnapshotListener { snapshot, _ ->
            onUpdate(snapshot?.toObject(Match::class.java))
        }
    }

    suspend fun updateMatch(match: Match) {
        db.collection("matches").document(match.id).set(match).await()
    }
}
