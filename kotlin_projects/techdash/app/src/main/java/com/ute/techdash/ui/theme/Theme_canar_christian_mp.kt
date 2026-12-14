package com.ute.techdash.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = TechBlue40Canar,
    onPrimary = Color.White,
    primaryContainer = TechBlueContainer40Canar,
    onPrimaryContainer = Color(0xFF001A41),
    secondary = CyanTeal40Canar,
    onSecondary = Color.White,
    secondaryContainer = CyanTealContainer40Canar,
    onSecondaryContainer = Color(0xFF001F24),
    error = SlateCoral40Canar,
    background = SurfaceLightCanar,
    onBackground = OnSurfaceLightCanar,
    surface = SurfaceLightCanar,
    onSurface = OnSurfaceLightCanar
)

private val DarkColorScheme = darkColorScheme(
    primary = TechBlue80Canar,
    onPrimary = Color(0xFF002E69),
    primaryContainer = TechBlueContainer80Canar,
    onPrimaryContainer = TechBlueContainer40Canar,
    secondary = CyanTeal80Canar,
    onSecondary = Color(0xFF00363D),
    secondaryContainer = CyanTealContainer80Canar,
    onSecondaryContainer = CyanTealContainer40Canar,
    error = SlateCoral80Canar,
    background = SurfaceDarkCanar,
    onBackground = OnSurfaceDarkCanar,
    surface = SurfaceDarkCanar,
    onSurface = OnSurfaceDarkCanar
)

@Composable
fun TechDashThemeCanar(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = TypographyCanar,
        content = content
    )
}