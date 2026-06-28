package remmytee.consult.audit.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = RemmyteeAccent,
    onPrimary = RemmyteeOnPrimary,
    secondary = RemmyteePrimary,
    tertiary = RemmyteeWarning,
    background = Color(0xFF0F1724),
    surface = Color(0xFF172033),
    onBackground = Color(0xFFF6F8FB),
    onSurface = Color(0xFFF6F8FB),
    onSurfaceVariant = Color(0xFFC3CCD8),
    outline = Color(0xFF536174),
    error = RemmyteeError,
)

private val LightColorScheme = lightColorScheme(
    primary = RemmyteePrimary,
    onPrimary = RemmyteeOnPrimary,
    secondary = RemmyteeAccent,
    onSecondary = RemmyteeOnPrimary,
    tertiary = RemmyteeWarning,
    background = RemmyteeBackground,
    onBackground = RemmyteeOnSurface,
    surface = RemmyteeSurface,
    onSurface = RemmyteeOnSurface,
    surfaceVariant = Color(0xFFECF1F7),
    onSurfaceVariant = RemmyteeMuted,
    outline = RemmyteeBorder,
    error = RemmyteeError,
)

@Composable
fun ServiceSkeletonTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
