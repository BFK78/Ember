package com.example.ember.core.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * 4px spacing grid plus semantic sizes.
 * Options ≥ 56dp tall · everything else ≥ 48dp · screen margin 20dp · option gap 12dp.
 */
@Immutable
data class EmberSpacing(
    val space4: Dp = 4.dp,
    val space8: Dp = 8.dp,
    val space12: Dp = 12.dp,
    val space16: Dp = 16.dp,
    val space20: Dp = 20.dp,
    val space24: Dp = 24.dp,
    val screenMargin: Dp = 20.dp,
    val optionGap: Dp = 12.dp,
    val minOptionHeight: Dp = 56.dp,
    val minTouchTarget: Dp = 48.dp,
)

val EmberSpacingDefaults = EmberSpacing()

val LocalEmberSpacing = staticCompositionLocalOf { EmberSpacingDefaults }
