package com.example.ember.core.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

@Immutable
data class EmberColors(
    val bgBase: Color,
    val bgSurface: Color,
    val bgElevated: Color,
    val strokeSubtle: Color,
    val ember: Color,
    val emberDeep: Color,
    val correct: Color,
    val wrong: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textTertiary: Color,
    val tintCorrect: Color,
    val tintWrong: Color,
    /** primary/ember -> primary/ember-deep. Spent only when the streak ignites. */
    val emberGradient: Brush,
)

val DarkEmberColors = EmberColors(
    bgBase = EmberBgBase,
    bgSurface = EmberBgSurface,
    bgElevated = EmberBgElevated,
    strokeSubtle = EmberStrokeSubtle,
    ember = EmberPrimary,
    emberDeep = EmberPrimaryDeep,
    correct = EmberCorrect,
    wrong = EmberWrong,
    textPrimary = EmberTextPrimary,
    textSecondary = EmberTextSecondary,
    textTertiary = EmberTextTertiary,
    tintCorrect = EmberTintCorrect,
    tintWrong = EmberTintWrong,
    emberGradient = Brush.linearGradient(listOf(EmberPrimary, EmberPrimaryDeep)),
)

val LocalEmberColors = staticCompositionLocalOf { DarkEmberColors }
