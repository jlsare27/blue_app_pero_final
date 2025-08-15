package com.example.blue_app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/*private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF064B21),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFA5DC96),
    onPrimaryContainer = Color(0xFF002106),

    secondary = Color(0xFFAAE79F),
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFF94DA91),
    onSecondaryContainer = Color(0xFF002106),

    tertiary = Color(0xFF386A1F),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFB8F396),
    onTertiaryContainer = Color(0xFF082100),

    background = Color(0xFFA5DC96),
    onBackground = Color(0xFF002106),

    surface = Color(0xFF94DA91),
    onSurface = Color.Black,
    surfaceVariant = Color(0xFFE8F5E9),
    onSurfaceVariant = Color(0xFF414941),

    error = Color(0xFFBA1A1A),
    onError = Color.White,
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),

    outline = Color(0xFF717971),
    outlineVariant = Color(0xFFC1C9BE),
    scrim = Color(0xFF000000),
    inverseSurface = Color(0xFF1F3120),
    inverseOnSurface = Color(0xFFECF7E6),
    inversePrimary = Color(0xFF8AC77D)
)*/

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFFE91E63),        // Rosa fuerte para barra superior
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF8BBD0), // Rosa claro para contenedores
    onPrimaryContainer = Color(0xFF880E4F),

    secondary = Color(0xFFF48FB1),      // Rosa medio
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFFFCE4EC), // Rosa muy claro
    onSecondaryContainer = Color(0xFFAD1457),

    tertiary = Color(0xFFEC407A),       // Rosa intenso
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFF8BBD0),
    onTertiaryContainer = Color(0xFF880E4F),

    background = Color.White,           // Fondo blanco
    onBackground = Color.Black,

    surface = Color(0xFFFFF0F5),        // Rosa claro para tarjetas (LavenderBlush)
    onSurface = Color.Black,
    surfaceVariant = Color(0xFFFCE4EC), // Variante de rosa claro
    onSurfaceVariant = Color(0xFF4A4A4A),

    error = Color(0xFFB00020),
    onError = Color.White,
    errorContainer = Color(0xFFFFCDD2),
    onErrorContainer = Color(0xFF410002),

    outline = Color(0xFF9E9E9E),
    outlineVariant = Color(0xFFE0E0E0),
    scrim = Color(0x99000000),
    inverseSurface = Color(0xFF1F1F1F),
    inverseOnSurface = Color(0xFFF5F5F5),
    inversePrimary = Color(0xFFFF80AB)
)

@Composable
fun Blue_appTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}