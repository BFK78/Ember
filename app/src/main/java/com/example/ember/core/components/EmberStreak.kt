package com.example.ember.core.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ember.core.theme.EmberTheme
import com.example.ember.core.theme.emberColors
import com.example.ember.core.theme.emberType

@Composable
fun EmberStreakBadge(
    count: Int,
    modifier: Modifier = Modifier,
) {

    val colors = MaterialTheme.emberColors
    val lit = count >= 1
    val shape = RoundedCornerShape(999.dp)

    val glow = when (count) {
        3 -> 15.dp
        2 -> 7.dp
        1 -> 5.dp
        else -> 0.dp
    }

    Row(
        modifier = modifier
            .then(
                if (lit) Modifier.shadow(
                    elevation = glow,
                    shape = shape,
                    spotColor = colors.ember,
                    ambientColor = colors.ember
                ) else Modifier
            )
            .clip(shape)
            .background(if (lit) colors.bgElevated else colors.bgSurface)
            .border(
                if (lit) 1.5.dp else 1.dp,
                if (lit) colors.ember else colors.strokeSubtle,
                shape
            )
            .padding(start = 12.dp, end = 14.dp, top = 8.dp, bottom = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        EmberFlame(lit = lit, size = 18.dp)
        Text(
            text = count.toString(),
            style = MaterialTheme.emberType.uiButton,
            color = if (lit) colors.ember else colors.textTertiary,
        )
    }
}

enum class StreakDotState { Correct, Missed, Current, Upcoming }

@Composable
fun EmberStreakDots(
    dots: List<StreakDotState>,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        dots.forEach { StreakDot(it) }
    }
}

@Composable
private fun StreakDot(state: StreakDotState) {
    val colors = MaterialTheme.emberColors

    val color by animateColorAsState(
        targetValue = when (state) {
            StreakDotState.Correct -> colors.ember
            StreakDotState.Missed -> colors.wrong.copy(alpha = 0.55f)
            StreakDotState.Current -> colors.ember
            StreakDotState.Upcoming -> colors.textTertiary.copy(alpha = 0.35f)
        },
        animationSpec = tween(durationMillis = 320),
        label = "dotColor",
    )
    val dotSize by animateDpAsState(
        targetValue = when (state) {
            StreakDotState.Correct -> 11.dp
            StreakDotState.Current -> 9.dp
            else -> 7.dp
        },
        animationSpec = spring(dampingRatio = 0.4f, stiffness = Spring.StiffnessMedium),
        label = "dotSize",
    )
    val glow by animateDpAsState(
        targetValue = if (state == StreakDotState.Correct) 6.dp else 0.dp,
        animationSpec = tween(durationMillis = 320),
        label = "dotGlow",
    )

    Box(modifier = Modifier.size(18.dp), contentAlignment = Alignment.Center) {
        if (state == StreakDotState.Current) {
            val infinite = rememberInfiniteTransition(label = "dotPulse")
            val ping by infinite.animateFloat(
                initialValue = 1f,
                targetValue = 2.1f,
                animationSpec = infiniteRepeatable(
                    animation = tween(durationMillis = 900, easing = FastOutSlowInEasing),
                    repeatMode = RepeatMode.Restart,
                ),
                label = "ping",
            )
            Box(
                modifier = Modifier
                    .size(9.dp)
                    .scale(ping)
                    .alpha(((2.1f - ping) * 0.55f).coerceIn(0f, 1f))
                    .clip(CircleShape)
                    .background(colors.ember),
            )
        }
        Box(
            modifier = Modifier
                .then(
                    if (glow > 0.dp) {
                        Modifier.shadow(
                            glow,
                            CircleShape,
                            spotColor = colors.ember,
                            ambientColor = colors.ember
                        )
                    } else {
                        Modifier
                    },
                )
                .size(dotSize)
                .clip(CircleShape)
                .background(color),
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A0A0C, widthDp = 412)
@Composable
private fun EmberStreakPreview() {
    EmberTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.emberColors.bgBase)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                EmberStreakBadge(0)
                EmberStreakBadge(1)
                EmberStreakBadge(2)
                EmberStreakBadge(3)
            }
            EmberStreakDots(
                dots = List(10) { i ->
                    when {
                        i < 2 -> StreakDotState.Correct
                        i == 2 -> StreakDotState.Missed
                        i == 3 -> StreakDotState.Current
                        else -> StreakDotState.Upcoming
                    }
                },
            )
            EmberStreakDots(
                dots = List(10) { i ->
                    when {
                        i < 5 -> StreakDotState.Correct
                        i == 5 -> StreakDotState.Current
                        else -> StreakDotState.Upcoming
                    }
                },
            )
        }
    }
}
