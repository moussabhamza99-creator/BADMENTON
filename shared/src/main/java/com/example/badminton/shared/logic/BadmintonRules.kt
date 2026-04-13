package com.example.badminton.shared.logic

import com.example.badminton.shared.models.SetScore

object BadmintonRules {
    const val POINTS_TO_WIN_SET = 21
    const val MAX_POINTS = 30

    fun isSetOver(scoreA: Int, scoreB: Int): Boolean {
        if (scoreA >= MAX_POINTS || scoreB >= MAX_POINTS) return true
        if (scoreA >= POINTS_TO_WIN_SET || scoreB >= POINTS_TO_WIN_SET) {
            return kotlin.math.abs(scoreA - scoreB) >= 2
        }
        return false
    }

    fun getSetWinner(scoreA: Int, scoreB: Int): Int? {
        if (!isSetOver(scoreA, scoreB)) return null
        return if (scoreA > scoreB) 0 else 1
    }

    fun isMatchOver(sets: List<SetScore>): Boolean {
        val winsA = sets.count { getSetWinner(it.scoreA, it.scoreB) == 0 }
        val winsB = sets.count { getSetWinner(it.scoreA, it.scoreB) == 1 }
        return winsA >= 2 || winsB >= 2
    }
}
