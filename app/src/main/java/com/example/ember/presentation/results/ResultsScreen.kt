package com.example.ember.presentation.results

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ember.R
import com.example.ember.core.components.EmberFlame
import com.example.ember.core.components.EmberPrimaryButton
import com.example.ember.core.components.EmberStatCard
import com.example.ember.core.components.StatCardState
import com.example.ember.core.theme.EmberTheme
import com.example.ember.core.theme.emberColors
import com.example.ember.core.theme.emberType

@Immutable
data class ResultsUiState(
    val correct: Int,
    val total: Int,
    val skipped: Int,
    val longestStreak: Int,
)

@Composable
fun ResultsScreen(
    state: ResultsUiState,
    modifier: Modifier = Modifier,
    onRestart: () -> Unit = {},
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.emberColors.bgBase,
    ) { innerPadding ->
        ResultsContent(
            state = state,
            onRestart = onRestart,
            modifier = Modifier.padding(innerPadding),
        )
    }
}

@Composable
private fun ResultsContent(
    state: ResultsUiState,
    onRestart: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.emberColors
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 32.dp, start = 20.dp, end = 20.dp, bottom = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(28.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            EmberFlame(lit = true, size = 18.dp)
            Text(
                text = stringResource(R.string.app_name).uppercase(),
                style = MaterialTheme.emberType.uiEyebrow,
                color = colors.textSecondary,
            )
        }

        Text(
            text = stringResource(R.string.results_title),
            style = MaterialTheme.emberType.displayResultsHeadline,
            color = colors.textPrimary,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
        )

        ScoreMedallion(correct = state.correct, total = state.total)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            EmberStatCard(
                state.correct,
                stringResource(R.string.label_correct),
                StatCardState.Default,
                Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )
            EmberStatCard(
                state.skipped,
                stringResource(R.string.label_skipped),
                StatCardState.Default,
                Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )
            EmberStatCard(
                state.longestStreak,
                stringResource(R.string.label_longest_streak),
                StatCardState.Highlight,
                Modifier
                    .weight(1f)
                    .fillMaxHeight(),
            )
        }

        Spacer(Modifier.weight(1f))

        EmberPrimaryButton(label = stringResource(R.string.action_restart), onClick = onRestart)
    }
}

@Composable
private fun ScoreMedallion(
    correct: Int,
    total: Int,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.emberColors
    val fraction = if (total == 0) 0f else correct.toFloat() / total
    Box(modifier = modifier.size(168.dp), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val ring = 12.dp.toPx()
            val glow = 18.dp.toPx()
            val inset = 4.dp.toPx() + ring / 2f
            val arcSize = Size(size.width - inset * 2f, size.height - inset * 2f)
            val topLeft = Offset(inset, inset)
            val sweep = 360f * fraction

            drawCircle(color = colors.bgSurface, radius = 75.dp.toPx(), center = center)
            drawArc(
                color = colors.ember.copy(alpha = 0.15f),
                startAngle = -90f,
                sweepAngle = sweep,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = glow, cap = StrokeCap.Round),
            )
            drawArc(
                color = colors.strokeSubtle,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = ring),
            )
            drawArc(
                color = colors.ember,
                startAngle = -90f,
                sweepAngle = sweep,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = ring, cap = StrokeCap.Round),
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "$correct/$total",
                style = MaterialTheme.emberType.displayResultsHeadline,
                color = colors.textPrimary,
            )
            Text(
                text = stringResource(R.string.label_correct).uppercase(),
                style = MaterialTheme.emberType.uiEyebrow,
                color = colors.textSecondary,
            )
        }
    }
}

@Preview(name = "Results", widthDp = 412, heightDp = 917)
@Composable
private fun ResultsPreview() {
    EmberTheme {
        ResultsScreen(ResultsUiState(correct = 8, total = 10, skipped = 1, longestStreak = 5))
    }
}
