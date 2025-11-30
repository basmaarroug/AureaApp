package com.example.aureafashionapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Couleurs beige et neutres pour un style élégant et chic
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFFA67C52), // Beige doré principal - comme dans le logo
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF5F1EB), // Beige très clair
    onPrimaryContainer = Color(0xFF5D4037),

    secondary = Color(0xFF8D6E63), // Brun-beige secondaire
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFEFEBE9),
    onSecondaryContainer = Color(0xFF8D6E63),

    tertiary = Color(0xFFBCAAA4), // Beige grisâtre pour les accents
    onTertiary = Color.Black,

    background = Color(0xFFFAF9F7), // Fond beige très clair et élégant
    onBackground = Color(0xFF3E2723),

    surface = Color(0xFFFFFFFF), // Surface blanche pure
    onSurface = Color(0xFF3E2723),

    surfaceVariant = Color(0xFFF5F1EB), // Surface beige clair
    onSurfaceVariant = Color(0xFF6D4C41),

    outline = Color(0xFFD7CCC8), // Bordures beige gris
    outlineVariant = Color(0xFFE8E0DD),

    error = Color(0xFFBA1A1A),
    onError = Color.White
)

@Composable
fun AureaFashionAppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}