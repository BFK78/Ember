package com.example.ember.core.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ember.R
import com.example.ember.core.theme.EmberTheme
import com.example.ember.core.theme.emberColors
import com.example.ember.core.theme.emberType

@Composable
fun EmberAppBar(
    streakCount: Int,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.emberColors
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(40.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            EmberFlame(lit = true, size = 20.dp)
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.emberType.uiButton,
                color = colors.textPrimary
            )
        }
        EmberStreakBadge(count = streakCount)
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A0A0C, widthDp = 412)
@Composable
private fun EmberAppBarPreview() {
    EmberTheme {
        Row(
            modifier = Modifier
                .background(MaterialTheme.emberColors.bgBase)
                .padding(20.dp),
        ) {
            EmberAppBar(streakCount = 3)
        }
    }
}
