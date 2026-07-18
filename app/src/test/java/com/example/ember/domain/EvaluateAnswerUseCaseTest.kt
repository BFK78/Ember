package com.example.ember.domain

import com.example.ember.domain.usecase.EvaluateAnswerUseCase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class EvaluateAnswerUseCaseTest {

    private val evaluate = EvaluateAnswerUseCase()

    @Test
    fun `correct answer extends streak and does not ignite below threshold`() {
        val outcome = evaluate(selectedIndex = 1, correctIndex = 1, currentStreak = 1, longestStreak = 2)

        assertTrue(outcome.isCorrect)
        assertEquals(2, outcome.newStreak)
        assertEquals(2, outcome.longestStreak)
        assertFalse(outcome.streakIgnited)
    }

    @Test
    fun `streak ignites when it reaches three`() {
        val outcome = evaluate(selectedIndex = 0, correctIndex = 0, currentStreak = 2, longestStreak = 2)

        assertTrue(outcome.isCorrect)
        assertEquals(3, outcome.newStreak)
        assertEquals(3, outcome.longestStreak)
        assertTrue(outcome.streakIgnited)
    }

    @Test
    fun `wrong answer resets streak but preserves longest`() {
        val outcome = evaluate(selectedIndex = 0, correctIndex = 2, currentStreak = 4, longestStreak = 4)

        assertFalse(outcome.isCorrect)
        assertEquals(0, outcome.newStreak)
        assertEquals(4, outcome.longestStreak)
        assertFalse(outcome.streakIgnited)
    }

    @Test
    fun `longest streak grows past previous best`() {
        val outcome = evaluate(selectedIndex = 3, correctIndex = 3, currentStreak = 4, longestStreak = 4)

        assertEquals(5, outcome.newStreak)
        assertEquals(5, outcome.longestStreak)
        assertTrue(outcome.streakIgnited)
    }
}
