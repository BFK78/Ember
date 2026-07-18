package com.example.ember.core.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ember.core.theme.EmberTheme
import com.example.ember.core.theme.emberColors
import com.example.ember.core.theme.emberType

enum class StatCardState { Default, Highlight }

@Composable
fun EmberStatCard(
    number: Int,
    label: String,
    state: StatCardState,
    modifier: Modifier = Modifier,
) {

    val colors = MaterialTheme.emberColors
    val highlight = state == StatCardState.Highlight
    val shape = RoundedCornerShape(16.dp)

    Column(
        modifier = modifier
            .then(
                if (highlight)
                    Modifier.shadow(
                        10.dp,
                        shape,
                        spotColor = colors.ember,
                        ambientColor = colors.ember
                    )
                else
                    Modifier
            )
            .clip(shape)
            .background(colors.bgElevated)
            .border(
                width = if (highlight) 1.5.dp else 1.dp,
                color = if (highlight) colors.ember else colors.strokeSubtle,
                shape = shape,
            )
            .padding(horizontal = 16.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "$number",
                style = MaterialTheme.emberType.displayStatNumber,
                color = if (highlight) colors.ember else colors.textPrimary,
            )
            if (highlight) EmberFlame(lit = true, size = 24.dp)
        }
        Text(
            text = label.uppercase(),
            style = MaterialTheme.emberType.uiEyebrow,
            color = colors.textSecondary,
            textAlign = TextAlign.Center,
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A0A0C)
@Composable
private fun EmberStatCardPreview() {
    EmberTheme {
        Row(
            modifier = Modifier
                .background(MaterialTheme.emberColors.bgBase)
                .padding(20.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            EmberStatCard(8, "Correct", StatCardState.Default, Modifier.width(140.dp))
            EmberStatCard(8, "Correct", StatCardState.Highlight, Modifier.width(140.dp))
        }
    }
}
