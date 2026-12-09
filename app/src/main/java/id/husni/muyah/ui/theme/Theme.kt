package id.husni.muyah.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val MuyahLightColorScheme = lightColorScheme(
    primary = MainOrange,
    onPrimary = Color.White,
    secondary = SecondaryFontColor,
    onSecondary = Color.White,
    background = BackgroundLight,
    onBackground = TextPrimary,
    surface = SurfaceWhite,
    onSurface = TextPrimary
)

@Composable
fun MuyahTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MuyahLightColorScheme,
        typography = MuyahTypography,
        content = content
    )
}
