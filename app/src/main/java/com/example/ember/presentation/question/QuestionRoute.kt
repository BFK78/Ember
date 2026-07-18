package com.example.ember.presentation.question

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ember.R
import com.example.ember.core.components.EmberPrimaryButton
import com.example.ember.core.components.OptionState
import com.example.ember.core.components.StreakDotState
import com.example.ember.core.theme.emberColors
import com.example.ember.core.theme.emberType

@Composable
fun QuestionRoute(
    viewModel: QuestionViewModel,
    modifier: Modifier = Modifier,
) {

    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val haptics = LocalHapticFeedback.current

    when {
        state.isLoading -> LoadingContent(modifier)
        state.error != null -> ErrorContent(
            message = state.error!!,
            onRetry = { viewModel.onIntent(QuestionIntent.Load) },
            modifier
        )

        state.currentQuestion != null -> QuestionScreen(
            state = state.toQuestionUiState(context = context),
            onOptionClick = { index ->
                val isCorrect = index == state.currentQuestion?.correctOptionIndex
                haptics.performHapticFeedback(
                    if (isCorrect) HapticFeedbackType.Confirm else HapticFeedbackType.Reject
                )
                viewModel.onIntent(QuestionIntent.SelectOption(index))
            },
            onSkip = { viewModel.onIntent(QuestionIntent.Skip) },
            modifier = modifier,
        )
    }
}

private fun QuestionState.toQuestionUiState(context: Context): QuestionUiState {
    val question = currentQuestion!!
    val options = question.options.mapIndexed { index, label ->
        val optionState = when {
            !revealed -> OptionState.Default
            index == question.correctOptionIndex -> OptionState.Correct
            index == selectedIndex -> OptionState.WrongSelected
            else -> OptionState.Dimmed
        }
        QuestionOption(label, optionState)
    }

    val banner = when {
        revealed && streakIgnitedNow ->
            QuestionBanner.Celebration(
                context.getString(
                    R.string.banner_streak_ignited,
                    streak
                )
            )

        revealed && streakResetNow -> QuestionBanner.StreakReset
        else -> QuestionBanner.None
    }

    val streakDots = List(totalQuestions) { index ->
        when (results[index]) {
            true -> StreakDotState.Correct
            false -> StreakDotState.Missed
            null -> if (index == currentIndex) StreakDotState.Current else StreakDotState.Upcoming
        }
    }

    val footer = if (!revealed) {
        QuestionFooter.Skip
    } else {
        val correctAnswer = question.options[question.correctOptionIndex]
        when {
            streakIgnitedNow -> QuestionFooter.AutoAdvance(
                title = context.getString(R.string.footer_streak_title),
                titleTone = FooterTone.Ember,
                subtitle = context.getString(R.string.footer_streak_subtitle, streak),
            )

            lastAnswerCorrect -> QuestionFooter.AutoAdvance(
                title = context.getString(R.string.footer_correct_title),
                titleTone = FooterTone.Correct,
                subtitle = context.getString(R.string.footer_correct_subtitle),
            )

            else -> QuestionFooter.AutoAdvance(
                title = context.getString(
                    if (streakResetNow) R.string.footer_wrong_title_reset else R.string.footer_wrong_title,
                ),
                titleTone = FooterTone.Wrong,
                subtitle = context.getString(R.string.footer_wrong_subtitle, correctAnswer),
            )
        }
    }

    return QuestionUiState(
        streakCount = streak,
        streakDots = streakDots,
        questionNumber = currentIndex + 1,
        totalQuestions = totalQuestions,
        questionText = question.text,
        options = options,
        banner = banner,
        footer = footer,
    )
}

@Composable
private fun LoadingContent(modifier: Modifier = Modifier) {
    val colors = MaterialTheme.emberColors
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bgBase)
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        CircularProgressIndicator(color = colors.ember)
        Text(
            stringResource(R.string.loading_questions),
            style = MaterialTheme.emberType.uiBodySecondary,
            color = colors.textSecondary
        )
    }
}

@Composable
private fun ErrorContent(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.emberColors
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bgBase)
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = message,
            style = MaterialTheme.emberType.uiBodySecondary,
            color = colors.textSecondary,
            textAlign = TextAlign.Center,
        )
        EmberPrimaryButton(
            label = stringResource(R.string.action_try_again),
            onClick = onRetry,
            modifier = Modifier
        )
    }
}
