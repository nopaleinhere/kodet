package com.sedate.qrku.core.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Kotolog / Kolaa unified design tokens:
 * Crisp slate surfaces, pure white cards with subtle hairlines,
 * Sky Blue primary accent, Emerald success/toggles, Amber pills,
 * and high-contrast slate typography.
 */
object KodetColors {
    // Primary: Sky Blue
    val Primary = Color(0xFF0284C7)
    val PrimaryBright = Color(0xFF0EA5E9)
    val PrimaryLight = Color(0xFFE0F2FE)
    val PrimaryDark = Color(0xFF0369A1)

    // Secondary: Warm Amber
    val Amber = Color(0xFFB45309)
    val AmberBright = Color(0xFFD97706)
    val AmberLight = Color(0xFFFEF3C7)
    val AmberBorder = Color(0x59F59E0B)

    // Semantic: Emerald Success
    val Success = Color(0xFF059669)
    val SuccessLight = Color(0xFFDCFCE7)
    val SuccessDark = Color(0xFF15803D)

    // Semantic: Rose Danger
    val Danger = Color(0xFFDC2626)
    val DangerLight = Color(0xFFFEE2E2)

    // Creative Accent: Soft Violet
    val Violet = Color(0xFF7C3AED)
    val VioletLight = Color(0xFFEDE9FE)

    // Light Slate Surfaces & Hairlines
    val Background = Color(0xFFF1F5F9)
    val Surface = Color(0xFFFFFFFF)
    val SurfaceVariant = Color(0xFFE2E8F0)
    val Border = Color(0x1A0F172A) // rgba(15, 23, 42, 0.10)
    val SwitchOff = Color(0xFFCBD5E1)

    // High-Contrast Slate Typography
    val TextPrimary = Color(0xFF0F172A)
    val TextSecondary = Color(0xFF475569)
    val TextMuted = Color(0xFF64748B)

    // Dark Slate Surfaces (Kotolog Dark)
    val DarkBackground = Color(0xFF0B0F17)
    val DarkSurface = Color(0xFF131A26)
    val DarkSurfaceVariant = Color(0xFF1C2536)
    val DarkBorder = Color(0x2994A3B8) // rgba(148, 163, 184, 0.16)
    val DarkPrimary = Color(0xFF38BDF8)
    val DarkSuccess = Color(0xFF34D399)
    val DarkDanger = Color(0xFFF87171)
    val DarkTextPrimary = Color(0xFFF8FAFC)
    val DarkTextSecondary = Color(0xFF94A3B8)
}

// Legacy aliases mapped to Kotolog/Kolaa palette for compatibility
val lightGray = KodetColors.Surface
val Grey100 = KodetColors.Background
val Grey600 = KodetColors.TextSecondary
val darkCharcoal = KodetColors.TextPrimary
val dimGray = KodetColors.TextSecondary
val charcoalGray = Color(0xFF334155)
val peach = KodetColors.AmberLight
val lightGreen = KodetColors.SuccessLight
val electricPurple = KodetColors.PrimaryBright
val midnightIndigo = KodetColors.PrimaryDark

val LightColorScheme = lightColorScheme(
    primary = KodetColors.Primary,
    onPrimary = Color.White,
    primaryContainer = KodetColors.PrimaryLight,
    onPrimaryContainer = KodetColors.PrimaryDark,

    secondary = KodetColors.Amber,
    onSecondary = Color.White,
    secondaryContainer = KodetColors.AmberLight,
    onSecondaryContainer = KodetColors.Amber,

    tertiary = KodetColors.Success,
    onTertiary = Color.White,
    tertiaryContainer = KodetColors.SuccessLight,
    onTertiaryContainer = KodetColors.SuccessDark,

    error = KodetColors.Danger,
    onError = Color.White,
    errorContainer = KodetColors.DangerLight,
    onErrorContainer = Color(0xFF991B1B),

    background = KodetColors.Background,
    onBackground = KodetColors.TextPrimary,

    surface = KodetColors.Surface,
    onSurface = KodetColors.TextPrimary,

    surfaceVariant = KodetColors.SurfaceVariant,
    onSurfaceVariant = KodetColors.TextSecondary,

    outline = KodetColors.SwitchOff,
    outlineVariant = KodetColors.Border,
)

val DarkColorScheme = darkColorScheme(
    primary = KodetColors.DarkPrimary,
    onPrimary = KodetColors.DarkBackground,
    primaryContainer = Color(0xFF0C4A6E),
    onPrimaryContainer = KodetColors.PrimaryLight,

    secondary = Color(0xFFF59E0B),
    onSecondary = KodetColors.DarkBackground,
    secondaryContainer = Color(0xFF451A03),
    onSecondaryContainer = KodetColors.AmberLight,

    tertiary = KodetColors.DarkSuccess,
    onTertiary = KodetColors.DarkBackground,
    tertiaryContainer = Color(0xFF064E3B),
    onTertiaryContainer = KodetColors.SuccessLight,

    error = KodetColors.DarkDanger,
    onError = KodetColors.DarkBackground,
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = KodetColors.DangerLight,

    background = KodetColors.DarkBackground,
    onBackground = KodetColors.DarkTextPrimary,

    surface = KodetColors.DarkSurface,
    onSurface = KodetColors.DarkTextPrimary,

    surfaceVariant = KodetColors.DarkSurfaceVariant,
    onSurfaceVariant = KodetColors.DarkTextSecondary,

    outline = Color(0xFF334155),
    outlineVariant = KodetColors.DarkBorder,
)
