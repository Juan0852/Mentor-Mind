package com.mentormindapp.mentormind.ui.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// Esquinas y radios usados por MaterialTheme

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),   // Chips, pequeños contenedores
    small = RoundedCornerShape(8.dp),        // Componentes pequeños / cards chicas
    medium = RoundedCornerShape(12.dp),      // Cards, botones comunes
    large = RoundedCornerShape(16.dp),       // Superficies grandes
    extraLarge = RoundedCornerShape(24.dp) // Diálogos, contenedores destacados
)

///Shapes especiales
val FabShape = CircleShape
