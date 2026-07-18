package com.example.ember.presentation.question

import com.example.ember.domain.model.Question

data class QuestionState(
    val isLoading: Boolean = true,
    val error: String? = null,
    val questions: List<Question> = emptyList(),
    val currentIndex: Int = 0,
    val selectedIndex: Int? = null,
    val revealed: Boolean = false,
    val lastAnswerCorrect: Boolean = false,
    val streakIgnitedNow: Boolean = false,
    val streakResetNow: Boolean = false,
    val streak: Int = 0,
    val longestStreak: Int = 0,
    val correctCount: Int = 0,
    val skippedCount: Int = 0,
    val results: Map<Int, Boolean> = emptyMap(),
) {
    val totalQuestions: Int get() = questions.size
    val currentQuestion: Question? get() = questions.getOrNull(currentIndex)
}

sealed interface QuestionIntent {
    data object Load : QuestionIntent
    data class SelectOption(val index: Int) : QuestionIntent
    data object Skip : QuestionIntent
}

sealed interface QuestionEffect {
    data class NavigateToResults(
        val correct: Int,
        val total: Int,
        val skipped: Int,
        val longestStreak: Int,
    ) : QuestionEffect
}
