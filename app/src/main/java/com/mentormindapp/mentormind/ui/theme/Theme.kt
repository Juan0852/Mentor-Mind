package com.mentormindapp.mentormind.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = md_theme_light_primary,                           // Botones primarios, elementos destacados
    onPrimary = md_theme_light_onPrimary,                       // Texto sobre primary

    primaryContainer = md_theme_light_primaryContainer,         // Cards o fondos suaves relacionados al primary
    onPrimaryContainer = md_theme_light_onPrimaryContainer,     // Texto sobre primaryContainer

    secondary = md_theme_light_secondary,                       // Elementos secundarios o acentos
    onSecondary = md_theme_light_onSecondary,                   // Texto sobre secondary

    secondaryContainer = md_theme_light_secondaryContainer,     // Fondos suaves del secondary
    onSecondaryContainer = md_theme_light_onSecondaryContainer, // Texto sobre secondaryContainer

    tertiary = md_theme_light_tertiary,                         // Uso alternativo para chips o detalles
    onTertiary = md_theme_light_onTertiary,                     // Texto sobre tertiary

    background = md_theme_light_background,                     // Fondo general de la app
    onBackground = md_theme_light_onBackground,                 // Texto principal sobre el fondo

    surface = md_theme_light_surface,                           // Superficies como Cards, diálogos
    onSurface = md_theme_light_onSurface,                       // Texto sobre las superficies

    surfaceVariant = md_theme_light_surfaceVariant,
    error = md_theme_light_error,                               // Elementos que indican error
    onError = md_theme_light_onError,                            // Texto dentro de error


    surfaceContainerHigh = md_theme_light_surfaceContainerHigh,
    onSurfaceVariant = md_theme_light_onSurfaceVariant,

    outlineVariant = md_theme_light_outlineVariant,
)

// Aplicación global del tema Material 3
@Composable
fun MentorMindTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography,
        shapes = AppShapes,
        content = content
    )
}
