package com.example.badminton.shared.models

data class Player(
    val id: String = "",
    val name: String = ""
)

data class User(
    val uid: String = "",
    val email: String = "",
    val role: String = "referee" // "admin" or "referee"
)

data class Tournament(
    val id: String = "",
    val name: String = "",
    val date: Long = System.currentTimeMillis()
)

data class SetScore(
    val scoreA: Int = 0,
    val scoreB: Int = 0
)

data class Match(
    val id: String = "",
    val tournamentId: String = "",
    val playerA: String = "",
    val playerB: String = "",
    val refereeId: String = "",
    val court: String = "",
    val round: String = "", // Quart, Demi, Finale
    val sets: List<SetScore> = listOf(SetScore(), SetScore(), SetScore()),
    val currentSet: Int = 0,
    val status: String = "PENDING", // PENDING, ONGOING, COMPLETED
    val winner: String? = null
)
