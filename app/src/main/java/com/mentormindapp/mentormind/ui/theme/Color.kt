package com.mentormindapp.mentormind.ui.theme

import androidx.compose.ui.graphics.Color

// ---- BRAND PALETTE (Base Colors) ----
val TurquoisePrimary = Color(0xFF3EB0B0)         // Color principal de marca
val OrangeSecondary = Color(0xFFF09340)          // Color secundario de acentos
val LightGray = Color(0xFFEFEFEF)                // Fondo claro o superficies
val SoftPeach = Color(0xFFFFB997)                // Tono complementario o emocional
val DeepGray = Color(0xFF3C3C3C)                 // Texto, bordes, elementos fuertes

// ---- ERROR COLOR ----
val ErrorRed = Color(0xFFD32F2F)                 // Fondo o elementos de error
val OnError = Color.White                               // Texto o iconos dentro del color de error

// ---- LIGHT THEME ROLES ----
val md_theme_light_primary = TurquoisePrimary              // Botones principales, elementos destacados
val md_theme_light_onPrimary = Color.White                 // Texto o iconos sobre primary

val md_theme_light_primaryContainer = Color(0xFF71D4D4)    // Cards, chips o contenedores suaves relacionados al primary
val md_theme_light_onPrimaryContainer = DeepGray                   // Texto sobre primaryContainer

val md_theme_light_secondary = OrangeSecondary                     // Acentos secundarios, botones menos importantes
val md_theme_light_onSecondary = Color.White                       // Texto sobre secondary

val md_theme_light_secondaryContainer = Color(0xFFFFD6A8)  // Contenedores suaves del secondary
val md_theme_light_onSecondaryContainer = DeepGray         // Texto sobre secondaryContainer

val md_theme_light_tertiary = SoftPeach                    // Color alternativo para chips, detalles o ilustraciones
val md_theme_light_onTertiary = DeepGray                   // Texto sobre tertiary

val md_theme_light_background: Color = LightGray                  // Fondo general de la app
val md_theme_light_onBackground = DeepGray                 // Texto principal sobre el fondo

val md_theme_light_surface = Color.White                   // Superficies como Cards y diálogos
val md_theme_light_onSurface = DeepGray                    // Texto encima de surface

val md_theme_light_error = ErrorRed                        // Elementos o contenedores que indican error
val md_theme_light_onError = OnError                       // Texto dentro de errores
