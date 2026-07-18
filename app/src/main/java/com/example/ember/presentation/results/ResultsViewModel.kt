package com.example.ember.presentation.results

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ResultsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    val state: ResultsUiState = ResultsUiState(
        correct = savedStateHandle.get<Int>(ARG_CORRECT) ?: 0,
        total = savedStateHandle.get<Int>(ARG_TOTAL) ?: 0,
        skipped = savedStateHandle.get<Int>(ARG_SKIPPED) ?: 0,
        longestStreak = savedStateHandle.get<Int>(ARG_LONGEST_STREAK) ?: 0,
    )

    companion object {
        const val ARG_CORRECT = "correct"
        const val ARG_TOTAL = "total"
        const val ARG_SKIPPED = "skipped"
        const val ARG_LONGEST_STREAK = "longestStreak"
    }
}
