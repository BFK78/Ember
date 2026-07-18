package com.example.ember.core.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ember.core.theme.EmberTheme
import com.example.ember.core.theme.emberColors
import com.example.ember.core.theme.emberType

@Composable
fun EmberProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    label: String? = null,
) {

    val colors = MaterialTheme.emberColors
    val trackShape = RoundedCornerShape(2.dp)

    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessLow,
        ),
        label = "progress",
    )

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        if (label != null) {
            Text(
                text = label.uppercase(),
                style = MaterialTheme.emberType.uiEyebrow,
                color = colors.textSecondary,
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .clip(trackShape)
                .background(colors.strokeSubtle),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animatedProgress)
                    .fillMaxHeight()
                    .clip(trackShape)
                    .background(colors.ember),
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A0A0C, widthDp = 412)
@Composable
private fun EmberProgressBarPreview() {
    EmberTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.emberColors.bgBase)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            EmberProgressBar(0.1f, label = "Question 1 of 10")
            EmberProgressBar(0.3f, label = "Question 3 of 10")
            EmberProgressBar(0.6f, label = "Question 6 of 10")
            EmberProgressBar(1.0f, label = "Question 10 of 10")
        }
    }
}
