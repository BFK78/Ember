package com.example.ember.core.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ember.core.theme.EmberTheme
import com.example.ember.core.theme.emberColors
import com.example.ember.core.theme.emberType

@Composable
fun EmberCelebrationBanner(
    text: String,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.emberColors
    val shape = RoundedCornerShape(999.dp)
    val infinite = rememberInfiniteTransition(label = "bannerGlow")
    val glow by infinite.animateFloat(
        initialValue = 8f,
        targetValue = 18f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "glow",
    )
    Row(
        modifier = modifier
            .shadow(
                glow.dp,
                shape,
                spotColor = colors.ember,
                ambientColor = colors.ember
            )
            .clip(shape)
            .background(colors.bgElevated)
            .border(1.dp, colors.ember, shape)
            .padding(start = 14.dp, end = 16.dp, top = 7.dp, bottom = 7.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        EmberFlame(lit = true, size = 20.dp)
        Text(
            text = text,
            style = MaterialTheme.emberType.uiButton,
            color = colors.ember
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A0A0C)
@Composable
private fun EmberCelebrationBannerPreview() {
    EmberTheme {
        Row(
            modifier = Modifier
                .background(MaterialTheme.emberColors.bgBase)
                .padding(20.dp),
        ) {
            EmberCelebrationBanner("You're on fire — 3 streak")
        }
    }
}
