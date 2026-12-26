package com.example.ripple.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Immutable
data class RippleColors(
    val isDark: Boolean,
    val bg: Color,
    val panel: Color,
    val wash: Color,
    val line: Color,
    val ink: Color,
    val muted: Color,
    val accent: Color,
    val onAccent: Color,
    val radarDot: Color,
    val backgroundBrush: Brush,
    val base: Color,
    val blue: Color,
    val mint: Color,
    val mintWash: Color
)

val DarkRipple = RippleColors(
    isDark = true,
    bg = Color(0xFF0A0F24),
    panel = Color(0xFF141C3B),
    wash = Color(0xFF1E2B58),
    line = Color(0x2E9BB6FF),
    ink = Color(0xFFF6F8FF),
    muted = Color(0xFFA7B3D1),
    accent = Color(0xFFAEC6FF),
    onAccent = Color(0xFF0B132B),
    radarDot = Color(0xFF6BE0C8),
    backgroundBrush = Brush.verticalGradient(
        0.0f to Color(0xFF0D3B4C),
        0.42f to Color(0xFF0B1028),
        1.0f to Color(0xFF24164D)
    ),
    base = Color(0xFF0A0F24),
    blue = Color(0xFF3B6EFF),
    mint = Color(0xFF6BE0C8),
    mintWash = Color(0x266BE0C8)
)

val LightRipple = RippleColors(
    isDark = false,
    bg = Color(0xFFECEFFA),
    panel = Color(0xFFFFFFFF),
    wash = Color(0xFFDDE4FA),
    line = Color(0x26101B42),
    ink = Color(0xFF0D1636),
    muted = Color(0xFF5A6582),
    accent = Color(0xFF2B56D6),
    onAccent = Color(0xFFFFFFFF),
    radarDot = Color(0xFF1E6F5C),
    backgroundBrush = Brush.verticalGradient(
        0.0f to Color(0xFFD9EEF7),
        0.45f to Color(0xFFEAF0FF),
        1.0f to Color(0xFFE1DCFA)
    ),
    base = Color(0xFFECEFFA),
    blue = Color(0xFF2B56D6),
    mint = Color(0xFF1E6F5C),
    mintWash = Color(0x1F1E6F5C)
)

val LocalRipple = staticCompositionLocalOf { DarkRipple }

private val RippleDarkColorScheme = darkColorScheme(
    primary = DarkRipple.accent,
    onPrimary = DarkRipple.onAccent,
    background = DarkRipple.bg,
    onBackground = DarkRipple.ink,
    surface = DarkRipple.panel,
    onSurface = DarkRipple.ink,
    surfaceVariant = DarkRipple.wash,
    onSurfaceVariant = DarkRipple.muted,
    outline = DarkRipple.line
)

private val RippleLightColorScheme = lightColorScheme(
    primary = LightRipple.accent,
    onPrimary = LightRipple.onAccent,
    background = LightRipple.bg,
    onBackground = LightRipple.ink,
    surface = LightRipple.panel,
    onSurface = LightRipple.ink,
    surfaceVariant = LightRipple.wash,
    onSurfaceVariant = LightRipple.muted,
    outline = LightRipple.line
)

private val RippleShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(17.dp),
    large = RoundedCornerShape(24.dp)
)

private val RippleTypography = Typography(
    headlineLarge = TextStyle(
        fontSize = 40.sp,
        lineHeight = 44.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = (-0.8).sp
    ),
    bodyMedium = TextStyle(
        fontSize = 14.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.Normal
    ),
    labelSmall = TextStyle(
        fontSize = 10.sp,
        lineHeight = 14.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 1.6.sp
    )
)

@Composable
fun RippleTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val tokens = if (darkTheme) DarkRipple else LightRipple
    val colorScheme = if (darkTheme) RippleDarkColorScheme else RippleLightColorScheme

    CompositionLocalProvider(LocalRipple provides tokens) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = RippleTypography,
            shapes = RippleShapes,
            content = content
        )
    }
}

fun ripplePanelRadius(defaultRadius: Dp = 17.dp): Dp = defaultRadius