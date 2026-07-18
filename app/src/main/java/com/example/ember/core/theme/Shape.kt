package com.example.ember.core.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

@Immutable
data class EmberShapes(
    val card: Shape,  // 16dp — cards, option buttons
    val pill: Shape,  // 28dp — buttons
    val badge: Shape, // full — streak badge / dots
)

val EmberShapesDefaults = EmberShapes(
    card = RoundedCornerShape(16.dp),
    pill = RoundedCornerShape(28.dp),
    badge = CircleShape,
)

val LocalEmberShapes = staticCompositionLocalOf { EmberShapesDefaults }

val EmberMaterialShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(28.dp),
)
