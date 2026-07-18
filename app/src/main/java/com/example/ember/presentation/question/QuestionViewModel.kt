package com.example.ember.presentation.question

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ember.R
import com.example.ember.domain.repository.QuizRepository
import com.example.ember.domain.usecase.EvaluateAnswerUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class QuestionViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val repository: QuizRepository,
    private val evaluateAnswer: EvaluateAnswerUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(QuestionState())
    val state: StateFlow<QuestionState> = _state.asStateFlow()

    private val _effects = Channel<QuestionEffect>(Channel.BUFFERED)
    val effects: Flow<QuestionEffect> = _effects.receiveAsFlow()

    private var autoAdvanceJob: Job? = null

    init {
        onIntent(QuestionIntent.Load)
    }

    fun onIntent(intent: QuestionIntent) {
        when (intent) {
            QuestionIntent.Load -> load()
            is QuestionIntent.SelectOption -> selectOption(intent.index)
            QuestionIntent.Skip -> skip()
        }
    }

    private fun load() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            runCatching { repository.getQuestions() }
                .onSuccess { questions ->
                    _state.value = QuestionState(isLoading = false, questions = questions)
                }
                .onFailure { e ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = e.message ?: context.getString(R.string.error_generic)
                        )
                    }
                }
        }
    }

    private fun selectOption(index: Int) {
        val current = _state.value
        val question = current.currentQuestion ?: return
        if (current.revealed) return // ignore taps after the answer is locked in

        val outcome = evaluateAnswer(
            selectedIndex = index,
            correctIndex = question.correctOptionIndex,
            currentStreak = current.streak,
            longestStreak = current.longestStreak,
        )
        _state.update {
            it.copy(
                selectedIndex = index,
                revealed = true,
                lastAnswerCorrect = outcome.isCorrect,
                streak = outcome.newStreak,
                longestStreak = outcome.longestStreak,
                streakIgnitedNow = outcome.streakIgnited,
                streakResetNow = !outcome.isCorrect && current.streak > 0,
                correctCount = it.correctCount + if (outcome.isCorrect) 1 else 0,
                results = it.results + (it.currentIndex to outcome.isCorrect),
            )
        }
        scheduleAutoAdvance()
    }

    private fun skip() {
        if (_state.value.revealed) return
        _state.update {
            it.copy(
                skippedCount = it.skippedCount + 1,
                results = it.results + (it.currentIndex to false),
            )
        }
        advance()
    }

    private fun scheduleAutoAdvance() {
        autoAdvanceJob?.cancel()
        autoAdvanceJob = viewModelScope.launch {
            delay(AUTO_ADVANCE_MILLIS.milliseconds)
            advance()
        }
    }

    private fun advance() {
        autoAdvanceJob?.cancel()
        val current = _state.value
        val next = current.currentIndex + 1
        if (next >= current.questions.size) {
            viewModelScope.launch {
                _effects.send(
                    QuestionEffect.NavigateToResults(
                        correct = current.correctCount,
                        total = current.totalQuestions,
                        skipped = current.skippedCount,
                        longestStreak = current.longestStreak,
                    )
                )
            }
        } else {
            _state.update {
                it.copy(
                    currentIndex = next,
                    selectedIndex = null,
                    revealed = false,
                    lastAnswerCorrect = false,
                    streakIgnitedNow = false,
                    streakResetNow = false,
                )
            }
        }
    }

    companion object {
        const val AUTO_ADVANCE_MILLIS = 3_000L
    }
}
