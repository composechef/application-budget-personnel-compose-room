package com.composechef.tirelire.core.designsystem.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColors =
    lightColorScheme(
        primary = Pine,
        onPrimary = Color.White,
        primaryContainer = Color(0xFFD6EDE1),
        onPrimaryContainer = Color(0xFF0F2E22),
        inversePrimary = Mint,
        secondary = Color(0xFF8A5A1F),
        onSecondary = Color.White,
        secondaryContainer = Color(0xFFF6E3C9),
        onSecondaryContainer = Color(0xFF2E1C05),
        tertiary = Color(0xFF3D5A80),
        onTertiary = Color.White,
        tertiaryContainer = Color(0xFFDCE6F5),
        onTertiaryContainer = Color(0xFF102033),
        background = Canvas,
        onBackground = Ink,
        surface = Canvas,
        onSurface = Ink,
        surfaceVariant = Color(0xFFECEAE3),
        onSurfaceVariant = Muted,
        surfaceTint = Pine,
        inverseSurface = Color(0xFF2F3531),
        inverseOnSurface = Color(0xFFF0EEE8),
        error = Color(0xFFB3261E),
        onError = Color.White,
        errorContainer = Color(0xFFF9DEDC),
        onErrorContainer = Color(0xFF410E0B),
        outline = Color(0xFF7C847F),
        outlineVariant = Color(0xFFDAD8D0),
        scrim = Color.Black,
        surfaceBright = Canvas,
        surfaceDim = Color(0xFFDCDAD3),
        surfaceContainerLowest = Color.White,
        surfaceContainerLow = Color(0xFFF4F2EC),
        surfaceContainer = Color(0xFFEFEDE6),
        surfaceContainerHigh = Color(0xFFE9E7E0),
        surfaceContainerHighest = Color(0xFFE3E1DA),
    )

/**
 * Chaque rôle est défini explicitement : sinon, Material 3 complète avec sa palette de base,
 * teintée de violet, qui ne s'accorde pas avec l'app.
 */
private val DarkColors =
    darkColorScheme(
        primary = Mint,
        onPrimary = Color(0xFF003825),
        primaryContainer = Color(0xFF0F4F38),
        onPrimaryContainer = Color(0xFFABF2CF),
        inversePrimary = Pine,
        secondary = Color(0xFFEDC18E),
        onSecondary = Color(0xFF452B00),
        secondaryContainer = Color(0xFF5E4113),
        onSecondaryContainer = Color(0xFFFFDDB6),
        tertiary = Color(0xFFA9C7F0),
        onTertiary = Color(0xFF0E2F50),
        tertiaryContainer = Color(0xFF2A4868),
        onTertiaryContainer = Color(0xFFD3E4FF),
        background = Night,
        onBackground = Mist,
        surface = Night,
        onSurface = Mist,
        surfaceVariant = Color(0xFF2A302C),
        onSurfaceVariant = Color(0xFFA9B1AB),
        surfaceTint = Mint,
        inverseSurface = Mist,
        inverseOnSurface = Color(0xFF2F3531),
        error = Color(0xFFF2B8B5),
        onError = Color(0xFF601410),
        errorContainer = Color(0xFF8C1D18),
        onErrorContainer = Color(0xFFF9DEDC),
        outline = Color(0xFF89918B),
        outlineVariant = Color(0xFF3D443F),
        scrim = Color.Black,
        surfaceBright = Color(0xFF393F3A),
        surfaceDim = Night,
        surfaceContainerLowest = Color(0xFF0E120F),
        surfaceContainerLow = Color(0xFF1A1F1B),
        surfaceContainer = Color(0xFF1E231F),
        surfaceContainerHigh = Color(0xFF282E2A),
        surfaceContainerHighest = Color(0xFF333934),
    )

/** `true` quand le thème sombre est actif. Les couleurs de [CategoryColor] s'en servent. */
internal val LocalDarkTheme = staticCompositionLocalOf { false }

/** La couleur des montants qui entrent, adaptée au thème clair ou sombre. */
val ColorScheme.income: Color
    @Composable
    @ReadOnlyComposable
    get() = if (LocalDarkTheme.current) IncomeDark else IncomeLight

/** La couleur des montants qui sortent, adaptée au thème clair ou sombre. */
val ColorScheme.expense: Color
    @Composable
    @ReadOnlyComposable
    get() = if (LocalDarkTheme.current) ExpenseDark else ExpenseLight

/**
 * Le thème de l'app. Sur Android 12 et plus, les couleurs viennent du fond d'écran de
 * l'utilisateur (Material You). Avant, l'app utilise sa propre palette verte.
 */
@Composable
fun TirelireTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }
    CompositionLocalProvider(LocalDarkTheme provides darkTheme) {
        MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
    }
}
