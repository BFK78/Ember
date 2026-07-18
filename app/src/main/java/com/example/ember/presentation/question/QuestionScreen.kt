package com.example.ember.presentation.question

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ember.R
import com.example.ember.core.components.EmberAppBar
import com.example.ember.core.components.EmberCelebrationBanner
import com.example.ember.core.components.EmberOptionButton
import com.example.ember.core.components.EmberProgressBar
import com.example.ember.core.components.EmberSkipButton
import com.example.ember.core.components.EmberStreakDots
import com.example.ember.core.components.OptionState
import com.example.ember.core.components.StreakDotState
import com.example.ember.core.theme.EmberTheme
import com.example.ember.core.theme.emberColors
import com.example.ember.core.theme.emberType

@Composable
fun QuestionScreen(
    state: QuestionUiState,
    modifier: Modifier = Modifier,
    onOptionClick: (Int) -> Unit = {},
    onSkip: () -> Unit = {},
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.emberColors.bgBase,
    ) { innerPadding ->
        QuestionContent(
            state = state,
            onOptionClick = onOptionClick,
            onSkip = onSkip,
            modifier = Modifier.padding(innerPadding),
        )
    }
}

@Composable
private fun QuestionContent(
    state: QuestionUiState,
    onOptionClick: (Int) -> Unit,
    onSkip: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.emberColors

    var lastCelebration by remember { mutableStateOf("") }
    val celebrationText = (state.banner as? QuestionBanner.Celebration)?.text
    if (celebrationText != null) lastCelebration = celebrationText

    val autoAdvanceRing = remember { Animatable(0f) }
    val isAutoAdvancing = state.footer is QuestionFooter.AutoAdvance
    LaunchedEffect(state.questionNumber, isAutoAdvancing) {
        if (isAutoAdvancing) {
            autoAdvanceRing.snapTo(0f)
            autoAdvanceRing.animateTo(
                targetValue = 1f,
                animationSpec = tween(
                    durationMillis = QuestionViewModel.AUTO_ADVANCE_MILLIS.toInt(),
                    easing = LinearEasing,
                ),
            )
        } else {
            autoAdvanceRing.snapTo(0f)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 24.dp, start = 20.dp, end = 20.dp, bottom = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
    ) {
        EmberAppBar(streakCount = state.streakCount)

        AnimatedVisibility(
            visible = celebrationText != null,
            enter = expandVertically(
                spring(
                    dampingRatio = 0.62f,
                    stiffness = Spring.StiffnessLow
                )
            ) +
                    fadeIn(tween(220)) +
                    scaleIn(
                        initialScale = 0.7f,
                        animationSpec = spring(
                            dampingRatio = 0.55f,
                            stiffness = Spring.StiffnessLow
                        )
                    ),
            exit = shrinkVertically(tween(200)) +
                    fadeOut(tween(140)) +
                    scaleOut(targetScale = 0.85f, animationSpec = tween(160)),
        ) {
            BannerSlot { EmberCelebrationBanner(text = lastCelebration) }
        }

        Spacer(Modifier.height(20.dp))

        EmberStreakDots(dots = state.streakDots)

        AnimatedVisibility(
            visible = state.banner is QuestionBanner.StreakReset,
            enter = expandVertically(
                spring(
                    dampingRatio = 0.8f,
                    stiffness = Spring.StiffnessMediumLow
                )
            ) +
                    fadeIn(tween(200)) +
                    slideInVertically(tween(220)) { -it / 2 },
            exit = shrinkVertically(tween(180)) + fadeOut(tween(120)),
        ) {
            BannerSlot { StreakResetNote() }
        }

        Spacer(Modifier.height(20.dp))

        EmberProgressBar(
            progress = state.questionNumber.toFloat() / state.totalQuestions,
            label = stringResource(
                R.string.question_progress,
                state.questionNumber,
                state.totalQuestions
            ),
        )

        Spacer(Modifier.height(32.dp))

        Text(
            text = state.questionText,
            style = MaterialTheme.emberType.displayQuestion,
            color = colors.textPrimary,
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(Modifier.height(28.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            state.options.forEachIndexed { index, option ->
                EmberOptionButton(
                    label = option.label,
                    state = option.state,
                    onClick = { onOptionClick(index) },
                )
            }
        }

        Spacer(Modifier.weight(1f))

        AnimatedContent(
            targetState = state.footer,
            contentKey = { it.contentKey },
            transitionSpec = {
                val enter = fadeIn(tween(260, delayMillis = 90)) +
                        slideInVertically(
                            spring(
                                dampingRatio = 0.7f,
                                stiffness = Spring.StiffnessLow
                            )
                        ) { it / 3 } +
                        scaleIn(initialScale = 0.9f, animationSpec = tween(260, delayMillis = 90))
                val exit = fadeOut(tween(130)) +
                        scaleOut(targetScale = 0.9f, animationSpec = tween(130))
                ContentTransform(
                    targetContentEnter = enter,
                    initialContentExit = exit,
                    sizeTransform = SizeTransform(clip = false) { _, _ ->
                        spring(dampingRatio = 0.82f, stiffness = Spring.StiffnessMediumLow)
                    },
                )
            },
            modifier = Modifier.fillMaxWidth(),
            label = "footer",
        ) { footer ->
            when (footer) {
                QuestionFooter.Skip -> EmberSkipButton(onClick = onSkip)
                is QuestionFooter.AutoAdvance -> AutoAdvanceFooter(
                    footer,
                    progress = autoAdvanceRing.value
                )
            }
        }
    }
}

private fun options(vararg pairs: Pair<String, OptionState>) =
    pairs.map { QuestionOption(it.first, it.second) }

private fun previewDots(
    total: Int = 10,
    correct: Set<Int> = emptySet(),
    missed: Set<Int> = emptySet(),
    current: Int = -1,
) = List(total) { i ->
    when (i) {
        in correct -> StreakDotState.Correct
        in missed -> StreakDotState.Missed
        current -> StreakDotState.Current
        else -> StreakDotState.Upcoming
    }
}

@Preview(name = "Default", widthDp = 412, heightDp = 917)
@Composable
private fun QuestionDefaultPreview() {
    EmberTheme {
        QuestionScreen(
            QuestionUiState(
                streakCount = 0,
                streakDots = previewDots(current = 0),
                questionNumber = 1,
                totalQuestions = 10,
                questionText = "What is the capital of France?",
                options = options(
                    "Berlin" to OptionState.Default,
                    "Paris" to OptionState.Default,
                    "Madrid" to OptionState.Default,
                    "Rome" to OptionState.Default,
                ),
            ),
        )
    }
}

@Preview(name = "Correct reveal", widthDp = 412, heightDp = 917)
@Composable
private fun QuestionCorrectPreview() {
    EmberTheme {
        QuestionScreen(
            QuestionUiState(
                streakCount = 2,
                streakDots = previewDots(correct = setOf(3, 4), current = 4),
                questionNumber = 5,
                totalQuestions = 10,
                questionText = "Which planet is known as the Red Planet?",
                options = options(
                    "Venus" to OptionState.Dimmed,
                    "Mars" to OptionState.Correct,
                    "Jupiter" to OptionState.Dimmed,
                    "Saturn" to OptionState.Dimmed,
                ),
                footer = QuestionFooter.AutoAdvance(
                    title = "Nice — that's correct",
                    titleTone = FooterTone.Correct,
                    subtitle = "Auto-advancing to the next question in 1s",
                ),
            ),
        )
    }
}

@Preview(name = "Wrong reveal", widthDp = 412, heightDp = 917)
@Composable
private fun QuestionWrongPreview() {
    EmberTheme {
        QuestionScreen(
            QuestionUiState(
                streakCount = 0,
                streakDots = previewDots(correct = setOf(2, 3, 4), missed = setOf(5), current = 5),
                questionNumber = 6,
                totalQuestions = 10,
                questionText = "Who painted the Mona Lisa?",
                options = options(
                    "Vincent van Gogh" to OptionState.WrongSelected,
                    "Pablo Picasso" to OptionState.Dimmed,
                    "Leonardo da Vinci" to OptionState.Correct,
                    "Rembrandt" to OptionState.Dimmed,
                ),
                banner = QuestionBanner.StreakReset,
                footer = QuestionFooter.AutoAdvance(
                    title = "Not quite — streak reset",
                    titleTone = FooterTone.Wrong,
                    subtitle = "The answer was Leonardo da Vinci · advancing in 1s",
                ),
            ),
        )
    }
}

@Preview(name = "Streak ignited", widthDp = 412, heightDp = 917)
@Composable
private fun QuestionStreakIgnitedPreview() {
    EmberTheme {
        QuestionScreen(
            QuestionUiState(
                streakCount = 3,
                streakDots = previewDots(correct = setOf(0, 1, 2), current = 2),
                questionNumber = 3,
                totalQuestions = 10,
                questionText = "Which planet is known as the Red Planet?",
                options = options(
                    "Venus" to OptionState.Dimmed,
                    "Mars" to OptionState.Correct,
                    "Jupiter" to OptionState.Dimmed,
                    "Saturn" to OptionState.Dimmed,
                ),
                banner = QuestionBanner.Celebration("You're on fire — 3 streak"),
                footer = QuestionFooter.AutoAdvance(
                    title = "You're on fire!",
                    titleTone = FooterTone.Ember,
                    subtitle = "3 correct in a row · auto-advancing in 1s",
                ),
            ),
        )
    }
}
