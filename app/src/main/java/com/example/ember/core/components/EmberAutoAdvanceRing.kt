package com.example.ember.core.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ember.core.theme.EmberTheme
import com.example.ember.core.theme.emberColors

@Composable
fun EmberAutoAdvanceRing(
    progress: Float,
    modifier: Modifier = Modifier,
    size: Dp = 52.dp,
) {
    val colors = MaterialTheme.emberColors
    val sweep = 360f * progress.coerceIn(0f, 1f)
    Canvas(modifier = modifier.size(size)) {
        val dim = this.size.minDimension
        val stroke = dim * 0.1f
        val inset = stroke / 2f
        val arcSize = Size(dim - stroke, dim - stroke)
        val topLeft = Offset(inset, inset)

        drawArc(
            color = colors.strokeSubtle,
            startAngle = 0f,
            sweepAngle = 360f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = stroke),
        )
        drawArc(
            color = colors.ember,
            startAngle = -90f,
            sweepAngle = sweep,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = stroke, cap = StrokeCap.Round),
        )

        val k = dim / 52f
        val chevron = Path().apply {
            moveTo(24.75f * k, 21.5f * k)
            lineTo(29.25f * k, 26f * k)
            lineTo(24.75f * k, 30.5f * k)
        }
        drawPath(
            path = chevron,
            color = colors.ember,
            style = Stroke(width = 1.8f * k, cap = StrokeCap.Round, join = StrokeJoin.Round),
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A0A0C)
@Composable
private fun EmberAutoAdvanceRingPreview() {
    EmberTheme {
        Row(
            modifier = Modifier
                .background(MaterialTheme.emberColors.bgBase)
                .padding(20.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            EmberAutoAdvanceRing(0.25f)
            EmberAutoAdvanceRing(0.5f)
            EmberAutoAdvanceRing(0.75f)
            EmberAutoAdvanceRing(1f)
        }
    }
}
