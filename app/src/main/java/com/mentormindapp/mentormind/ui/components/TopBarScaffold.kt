package com.mentormindapp.mentormind.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier



@Composable
fun TopBarScaffold(
    title: String,
    modifier: Modifier = Modifier,

    // Slot para la barra superior, donde se inyectará nuestro NavigationBarComponent
    topBar: @Composable () -> Unit = {
        NavigationBarComponent(title = title, actions = {}) // Por defecto, si no se especifica
    },

    // Slot para el contenido principal de la pantalla
    content: @Composable (paddingValues: PaddingValues) -> Unit
) {
    Scaffold(
        modifier = modifier,
        topBar = topBar,
        content = content
    )
}