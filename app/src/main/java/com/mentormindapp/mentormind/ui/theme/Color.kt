package com.mentormindapp.mentormind.ui.theme

import androidx.compose.ui.graphics.Color

// ---- Brand palette (base colors) ----
val NeutralWhite = Color(0xFFFFFFFF)
val TurquoisePrimary = Color(0xFF3EB0B0)
val TurquoisePrimaryContainer = Color(0xFF71D4D4)
val TurquoiseDisabled = Color(0xFF9FE5E5)
val OrangeSecondary = Color(0xFFF09340)
val PeachSecondaryContainer = Color(0xFFFFD6A8)
val SoftPeach = Color(0xFFFFB997)
val LightGray = Color(0xFFEFEFEF)
val InputContainerGray = Color(0xFFE3E3E3)
val DeepGray = Color(0xFF3C3C3C)
val PlaceholderGray = Color(0xFF6F6F6F)
val OutlineGray = Color(0xFFD3D3D3)
val InactiveTabTextGray = Color(0xFFBDBDBD)

// ---- Semantic colors ----
val ErrorRed = Color(0xFFD32F2F)
val OnError = Color(0xFFFFFFFF)

// ---- Light theme roles ----
val md_theme_light_primary = TurquoisePrimary // Botones principales, elementos destacados
val md_theme_light_onPrimary = NeutralWhite // Texto o iconos sobre primary

val md_theme_light_primaryContainer = TurquoisePrimaryContainer // Contenedores relacionados al primary
val md_theme_light_onPrimaryContainer = NeutralWhite // Texto sobre primaryContainer

val md_theme_light_secondary = OrangeSecondary // Acentos secundarios
val md_theme_light_onSecondary = NeutralWhite // Texto sobre secondary

val md_theme_light_secondaryContainer = PeachSecondaryContainer // Contenedores suaves del secondary
val md_theme_light_onSecondaryContainer = DeepGray // Texto sobre secondaryContainer

val md_theme_light_tertiary = SoftPeach // Color alternativo para chips/detalles
val md_theme_light_onTertiary = NeutralWhite // Texto sobre tertiary

val md_theme_light_background = LightGray // Fondo general de la app
val md_theme_light_onBackground = DeepGray // Texto principal sobre el fondo

val md_theme_light_surface = NeutralWhite // Superficies como cards y diálogos
val md_theme_light_onSurface = NeutralWhite // Texto encima de surface

val md_theme_light_error = ErrorRed // Elementos/contendores de error
val md_theme_light_onError = OnError // Texto dentro de error

// Para probar visualmente el estado disabled de botones desde el tema.
val md_theme_light_surfaceVariant = TurquoiseDisabled

// Contenedor del TextField (surfaceContainerHigh aproximado de la imagen)
val md_theme_light_surfaceContainerHigh = InputContainerGray

// Texto placeholder / íconos (onSurfaceVariant)
val md_theme_light_onSurfaceVariant = PlaceholderGray

// Borde no enfocado (outlineVariant)
val md_theme_light_outlineVariant = OutlineGray
