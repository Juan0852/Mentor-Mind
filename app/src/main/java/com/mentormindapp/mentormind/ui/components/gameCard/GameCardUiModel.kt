package com.mentormindapp.mentormind.ui.components.gameCard

import androidx.annotation.DrawableRes

/**
 * Modelo de datos inmutable que representa un único ítem (la tarjeta de juego).
 * El ViewModel es el único responsable de construir esta estructura.
 */
data class GameCardUiModel(
    val id: String,

    // Representa la imagen
    @DrawableRes val image: Int,

    val title: String,
    val authorName: String,

    // El precio ya está formateado para ser mostrado directamente (ej: "14.99 €")
    val formattedPrice: String,

    val technologyText: String,
    // Representa la etiqueta de la tecnología, como el logo de C++ en la imagen.
    @DrawableRes val technologyIcon: Int
)