package com.notecraft.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val NoteCraftLightColors = lightColorScheme(
    primary = TealPrimary,
    onPrimary = SurfaceWhite,
    primaryContainer = TealChipBg,
    onPrimaryContainer = TealDark,
    secondary = LeafGreen,
    onSecondary = SurfaceWhite,
    tertiary = AmberAccent,
    onTertiary = SurfaceWhite,
    background = CanvasSoft,
    onBackground = InkDark,
    surface = SurfaceWhite,
    onSurface = InkDark,
    surfaceVariant = FieldFill,
    onSurfaceVariant = InkMuted,
    outline = BorderSoft
)

val NoteCraftShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun NoteCraftTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = NoteCraftLightColors,
        typography = NoteCraftTypography,
        shapes = NoteCraftShapes,
        content = content
    )
}
