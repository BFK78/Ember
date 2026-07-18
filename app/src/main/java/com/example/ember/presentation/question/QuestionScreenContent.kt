package com.example.ember.presentation.question

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ember.R
import com.example.ember.core.components.EmberAutoAdvanceRing
import com.example.ember.core.components.OptionState
import com.example.ember.core.components.StreakDotState
import com.example.ember.core.theme.EmberTheme
import com.example.ember.core.theme.emberColors
import com.example.ember.core.theme.emberType

@Immutable
data class QuestionOption(val label: String, val state: OptionState)

/** Note shown under the app bar / streak dots. */
sealed interface QuestionBanner {
    data object None : QuestionBanner
    data object StreakReset : QuestionBanner

    @Immutable
    data class Celebration(val text: String) : QuestionBanner
}

/** Tone of the auto-advance caption title. */
enum class FooterTone { Correct, Wrong, Ember }

/** Bottom-of-screen footer: skip while unanswered, countdown after a reveal. */
sealed interface QuestionFooter {
    data object Skip : QuestionFooter

    @Immutable
    data class AutoAdvance(
        val title: String,
        val titleTone: FooterTone,
        val subtitle: String,
    ) : QuestionFooter

    /**
     * Stable identity of the footer *kind*. Used as the [AnimatedContent] content key so the
     * ring's per-frame progress updates in place, and only Skip↔AutoAdvance transitions animate.
     */
    val contentKey: Int
        get() = when (this) {
            Skip -> 0
            is AutoAdvance -> 1
        }
}

@Immutable
data class QuestionUiState(
    val streakCount: Int,
    val streakDots: List<StreakDotState>,
    val questionNumber: Int,
    val totalQuestions: Int,
    val questionText: String,
    val options: List<QuestionOption>,
    val banner: QuestionBanner = QuestionBanner.None,
    val footer: QuestionFooter = QuestionFooter.Skip,
)

@Composable
internal fun BannerSlot(content: @Composable () -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(20.dp))
        content()
    }
}

@Composable
internal fun StreakResetNote(modifier: Modifier = Modifier) {
    val colors = MaterialTheme.emberColors
    val shape = RoundedCornerShape(999.dp)
    Row(
        modifier = modifier
            .clip(shape)
            .background(colors.tintWrong)
            .border(1.dp, colors.wrong, shape)
            .padding(horizontal = 10.dp, vertical = 5.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_cross),
            contentDescription = null,
            tint = colors.wrong,
            modifier = Modifier.size(12.dp),
        )
        Text(
            text = stringResource(R.string.streak_reset_note),
            style = MaterialTheme.emberType.uiLabel,
            color = colors.wrong,
        )
    }
}

@Composable
internal fun AutoAdvanceFooter(
    footer: QuestionFooter.AutoAdvance,
    progress: Float,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.emberColors
    val shape = RoundedCornerShape(16.dp)
    val titleColor: Color = when (footer.titleTone) {
        FooterTone.Correct -> colors.correct
        FooterTone.Wrong -> colors.wrong
        FooterTone.Ember -> colors.ember
    }
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(colors.bgSurface)
            .border(1.dp, colors.strokeSubtle, shape)
            .padding(start = 16.dp, end = 18.dp, top = 14.dp, bottom = 14.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        EmberAutoAdvanceRing(progress = progress)
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Text(text = footer.title, style = MaterialTheme.emberType.uiButton, color = titleColor)
            Text(
                text = footer.subtitle,
                style = MaterialTheme.emberType.uiLabel,
                color = colors.textSecondary,
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A0A0C, widthDp = 412)
@Composable
private fun AutoAdvanceFooterPreview() {
    EmberTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.emberColors.bgBase)
                .padding(20.dp),
        ) {
            AutoAdvanceFooter(
                footer = QuestionFooter.AutoAdvance(
                    title = "Nice — that's correct",
                    titleTone = FooterTone.Correct,
                    subtitle = "Auto-advancing to the next question in 1s",
                ),
                progress = 0.5f,
            )
        }
    }
}
