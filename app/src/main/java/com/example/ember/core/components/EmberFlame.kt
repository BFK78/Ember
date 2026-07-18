package com.example.ember.core.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ember.R
import com.example.ember.core.theme.emberColors

@Composable
fun EmberFlame(
    lit: Boolean,
    modifier: Modifier = Modifier,
    size: Dp = 18.dp,
) {
    Image(
        painter = painterResource(R.drawable.ic_flame),
        contentDescription = null,
        modifier = modifier.size(size),
        colorFilter = if (lit)
            null
        else
            ColorFilter.tint(
                color = MaterialTheme.emberColors.textTertiary
            ),
    )
}
