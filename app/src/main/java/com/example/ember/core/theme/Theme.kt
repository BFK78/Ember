package com.example.ember.core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

/**
 * Ember is a dark-only "calm near-black study environment". No light scheme, no dynamic
 * color — the palette is fixed so boldness is spent only on the streak.
 */
private val EmberDarkColorScheme = darkColorScheme(
    primary = EmberPrimary,
    onPrimary = EmberBgBase,
    primaryContainer = EmberPrimaryDeep,
    onPrimaryContainer = EmberBgBase,
    secondary = EmberPrimaryDeep,
    onSecondary = EmberBgBase,
    tertiary = EmberCorrect,
    onTertiary = EmberBgBase,
    background = EmberBgBase,
    onBackground = EmberTextPrimary,
    surface = EmberBgSurface,
    onSurface = EmberTextPrimary,
    surfaceVariant = EmberBgElevated,
    onSurfaceVariant = EmberTextSecondary,
    outline = EmberStrokeSubtle,
    outlineVariant = EmberStrokeSubtle,
    error = EmberWrong,
    onError = EmberBgBase,
)

@Composable
fun EmberTheme(content: @Composable () -> Unit) {
    CompositionLocalProvider(
        LocalEmberColors provides DarkEmberColors,
        LocalEmberTypography provides EmberTypographyDefaults,
        LocalEmberShapes provides EmberShapesDefaults,
        LocalEmberSpacing provides EmberSpacingDefaults,
    ) {
        MaterialTheme(
            colorScheme = EmberDarkColorScheme,
            typography = EmberMaterialTypography,
            shapes = EmberMaterialShapes,
            content = content,
        )
    }
}

val MaterialTheme.emberColors: EmberColors
    @Composable @ReadOnlyComposable get() = LocalEmberColors.current

val MaterialTheme.emberType: EmberTypography
    @Composable @ReadOnlyComposable get() = LocalEmberTypography.current

val MaterialTheme.emberShapes: EmberShapes
    @Composable @ReadOnlyComposable get() = LocalEmberShapes.current

val MaterialTheme.emberSpacing: EmberSpacing
    @Composable @ReadOnlyComposable get() = LocalEmberSpacing.current
