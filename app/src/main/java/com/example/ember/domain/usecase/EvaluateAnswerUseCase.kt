package com.example.ember.domain.usecase

import com.example.ember.domain.model.AnswerOutcome
import javax.inject.Inject

class EvaluateAnswerUseCase @Inject constructor() {

    operator fun invoke(
        selectedIndex: Int,
        correctIndex: Int,
        currentStreak: Int,
        longestStreak: Int,
    ): AnswerOutcome {
        val isCorrect = selectedIndex == correctIndex
        val newStreak = if (isCorrect) currentStreak + 1 else 0
        return AnswerOutcome(
            isCorrect = isCorrect,
            newStreak = newStreak,
            longestStreak = maxOf(longestStreak, newStreak),
            streakIgnited = isCorrect && newStreak >= STREAK_THRESHOLD,
        )
    }

    companion object {
        const val STREAK_THRESHOLD = 3
    }
}
