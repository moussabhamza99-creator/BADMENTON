package com.example.badminton.shared.logic

import org.junit.Assert.*
import org.junit.Test

class BadmintonRulesTest {

    @Test
    fun testIsSetOver() {
        assertTrue(BadmintonRules.isSetOver(21, 19))
        assertFalse(BadmintonRules.isSetOver(20, 20))
        assertTrue(BadmintonRules.isSetOver(22, 20))
        assertFalse(BadmintonRules.isSetOver(29, 28))
        assertTrue(BadmintonRules.isSetOver(30, 29))
    }

    @Test
    fun testGetSetWinner() {
        assertEquals(0, BadmintonRules.getSetWinner(21, 10))
        assertEquals(1, BadmintonRules.getSetWinner(15, 21))
        assertNull(BadmintonRules.getSetWinner(10, 10))
    }
}
