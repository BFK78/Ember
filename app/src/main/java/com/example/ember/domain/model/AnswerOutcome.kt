package com.example.ember.domain.model

/** Result of evaluating one answer against the quiz's streak rules. */
data class AnswerOutcome(
    val isCorrect: Boolean,
    val newStreak: Int,
    val longestStreak: Int,
    val streakIgnited: Boolean,
)
