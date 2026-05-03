package com.kiloqky.openfaceit.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = Teal60,
    onPrimary = TextOnPrimary,
    primaryContainer = Teal20,
    onPrimaryContainer = Teal80,

    secondary = Gold60,
    onSecondary = Color(0xFF1F1600),
    secondaryContainer = Gold40,
    onSecondaryContainer = Gold80,

    tertiary = FaceitOrange60,
    onTertiary = TextOnOrange,
    tertiaryContainer = FaceitOrange40,
    onTertiaryContainer = FaceitOrange80,

    background = DarkNavy800,
    onBackground = TextPrimary,

    surface = DarkNavy600,
    onSurface = TextPrimary,
    surfaceVariant = DarkNavy500,
    onSurfaceVariant = TextSecondary,

    surfaceTint = Teal60,

    outline = OutlineTeal,
    outlineVariant = OutlineSubtle,

    error = StatusRed,
    onError = Color.White,
    errorContainer = StatusRedBg,
    onErrorContainer = StatusRed,

    inverseSurface = TextPrimary,
    inverseOnSurface = DarkNavy800,
    inversePrimary = Teal40,

    scrim = Color(0xCC000000),

    surfaceBright = DarkNavy300,
    surfaceDim = DarkNavy900,
    surfaceContainer = DarkNavy700,
    surfaceContainerHigh = DarkNavy500,
    surfaceContainerHighest = DarkNavy400,
    surfaceContainerLow = DarkNavy800,
    surfaceContainerLowest = DarkNavy900,
)

private val LightColorScheme = lightColorScheme(
    primary = Teal40,
    onPrimary = Color.White,
    primaryContainer = Teal80,
    onPrimaryContainer = Teal20,

    secondary = Gold40,
    onSecondary = Color.White,
    secondaryContainer = Gold80,
    onSecondaryContainer = Gold40,

    tertiary = FaceitOrange40,
    onTertiary = Color.White,
    tertiaryContainer = FaceitOrange80,
    onTertiaryContainer = FaceitOrange40,

    background = LightBackground,
    onBackground = DarkNavy800,

    surface = LightSurface,
    onSurface = DarkNavy800,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = DarkNavy400,

    outline = LightOutline,
    outlineVariant = Color(0xFFD6DDE3),

    error = StatusRed,
    onError = Color.White,
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
)

data class ExtendedColors(
    val statusGreen: Color,
    val statusGreenBg: Color,
    val statusRed: Color,
    val statusRedBg: Color,
    val statusYellow: Color,
    val glowTeal: Color,
    val cardBorderTeal: Color,
    val navBarBackground: Color,
    val navBarActive: Color,
    val navBarInactive: Color,
    val textMuted: Color,
    val faceitOrange: Color,
    val gold: Color,
)

val DarkExtendedColors = ExtendedColors(
    statusGreen = StatusGreen,
    statusGreenBg = StatusGreenBg,
    statusRed = StatusRed,
    statusRedBg = StatusRedBg,
    statusYellow = StatusYellow,
    glowTeal = GlowTeal,
    cardBorderTeal = CardBorderTeal,
    navBarBackground = NavBarBackground,
    navBarActive = NavBarActive,
    navBarInactive = NavBarInactive,
    textMuted = TextMuted,
    faceitOrange = FaceitOrange60,
    gold = Gold60,
)

val LightExtendedColors = ExtendedColors(
    statusGreen = StatusGreen,
    statusGreenBg = Color(0xFFE8F5E9),
    statusRed = StatusRed,
    statusRedBg = Color(0xFFFFEBEE),
    statusYellow = Color(0xFFFFC107),
    glowTeal = Color(0x1A00A88A),
    cardBorderTeal = Color(0xFFB2DFDB),
    navBarBackground = LightSurface,
    navBarActive = Teal40,
    navBarInactive = Color(0xFF9E9E9E),
    textMuted = Color(0xFF90A4AE),
    faceitOrange = FaceitOrange60,
    gold = Gold40,
)

val LocalExtendedColors = androidx.compose.runtime.staticCompositionLocalOf {
    DarkExtendedColors
}

@Composable
fun OpenFaceitTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = !darkTheme
            controller.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    androidx.compose.runtime.CompositionLocalProvider(
        LocalExtendedColors provides extendedColors
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}

object OpenFaceitTheme {
    val extendedColors: ExtendedColors
        @Composable
        get() = LocalExtendedColors.current
}
