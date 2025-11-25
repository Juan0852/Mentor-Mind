 package com.mentormindapp.mentormind.ui.theme

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Escala global de espaciados para toda la app
object Spacing {
    val XXS = 4.dp      // Separaciones muy pequeñas
    val XS = 8.dp       // Separaciones pequeñas
    val S = 12.dp       // Separación estándar corta
    val M = 16.dp       // Separación estándar general
    val L = 20.dp       // Separación amplia
    val XL = 24.dp      // Bloques grandes
    val XXL = 32.dp     // Espacios muy grandes, secciones completas
}

// -------- Composables verticales --------

@Composable
fun VerticalSpacerXXS() = Spacer(modifier = Modifier.height(Spacing.XXS))

@Composable
fun VerticalSpacerXS() = Spacer(modifier = Modifier.height(Spacing.XS))

@Composable
fun VerticalSpacerS() = Spacer(modifier = Modifier.height(Spacing.S))

@Composable
fun VerticalSpacerM() = Spacer(modifier = Modifier.height(Spacing.M))

@Composable
fun VerticalSpacerL() = Spacer(modifier = Modifier.height(Spacing.L))

@Composable
fun VerticalSpacerXL() = Spacer(modifier = Modifier.height(Spacing.XL))

@Composable
fun VerticalSpacerXXL() = Spacer(modifier = Modifier.height(Spacing.XXL))



// -------- Composables horizontales --------

@Composable
fun HorizontalSpacerXXS() = Spacer(modifier = Modifier.width(Spacing.XXS))

@Composable
fun HorizontalSpacerXS() = Spacer(modifier = Modifier.width(Spacing.XS))

@Composable
fun HorizontalSpacerS() = Spacer(modifier = Modifier.width(Spacing.S))

@Composable
fun HorizontalSpacerM() = Spacer(modifier = Modifier.width(Spacing.M))

@Composable
fun HorizontalSpacerL() = Spacer(modifier = Modifier.width(Spacing.L))

@Composable
fun HorizontalSpacerXL() = Spacer(modifier = Modifier.width(Spacing.XL))

@Composable
fun HorizontalSpacerXXL() = Spacer(modifier = Modifier.width(Spacing.XXL))
