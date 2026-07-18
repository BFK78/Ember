package com.example.ember.core.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

/**
 * Ember's type scale. Screens read `MaterialTheme.emberType.displayQuestion` etc. rather than
 * declaring ad-hoc [TextStyle] in feature code.
 */
@Immutable
data class EmberTypography(
    val displayResultsHeadline: TextStyle,
    val displayStatNumber: TextStyle,
    val displayQuestion: TextStyle,
    val uiOption: TextStyle,
    val uiButton: TextStyle,
    val uiBodySecondary: TextStyle,
    val uiEyebrow: TextStyle,
    val uiLabel: TextStyle,
)

val EmberTypographyDefaults = EmberTypography(
    displayResultsHeadline = TextStyle(
        fontFamily = SpaceGrotesk,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 38.sp,
    ),
    displayStatNumber = TextStyle(
        fontFamily = SpaceGrotesk,
        fontWeight = FontWeight.Bold,
        fontSize = 40.sp,
        lineHeight = 44.sp,
        fontFeatureSettings = "tnum", // tabular figures
    ),
    displayQuestion = TextStyle(
        fontFamily = SpaceGrotesk,
        fontWeight = FontWeight.Medium,
        fontSize = 24.sp,
        lineHeight = 32.sp,
    ),
    uiOption = TextStyle(
        fontFamily = Inter,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 24.sp,
    ),
    uiButton = TextStyle(
        fontFamily = Inter,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 24.sp,
    ),
    uiBodySecondary = TextStyle(
        fontFamily = Inter,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 24.sp,
    ),
    uiEyebrow = TextStyle(
        fontFamily = Inter,
        fontWeight = FontWeight.Medium,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.04.em, // +4% tracking; pair with UPPERCASE at call site
    ),
    uiLabel = TextStyle(
        fontFamily = Inter,
        fontWeight = FontWeight.Medium,
        fontSize = 13.sp,
        lineHeight = 18.sp,
    ),
)

val LocalEmberTypography = staticCompositionLocalOf { EmberTypographyDefaults }

/** Material3 [Typography] mapped from the Ember scale so stock Material text reads on-brand. */
val EmberMaterialTypography = Typography(
    headlineLarge = EmberTypographyDefaults.displayResultsHeadline,
    headlineMedium = EmberTypographyDefaults.displayQuestion,
    titleLarge = EmberTypographyDefaults.displayQuestion,
    bodyLarge = EmberTypographyDefaults.uiOption,
    bodyMedium = EmberTypographyDefaults.uiBodySecondary,
    labelLarge = EmberTypographyDefaults.uiButton,
    labelMedium = EmberTypographyDefaults.uiLabel,
    labelSmall = EmberTypographyDefaults.uiEyebrow,
)
