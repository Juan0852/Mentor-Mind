package com.mentormindapp.mentormind.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigationBarComponent(
    title: String,
    modifier: Modifier = Modifier,

    // Acción para el botón izquierdo (flecha de retroceso)
    onBackClicked: (() -> Unit)? = null,

    // Slot para las acciones de la derecha (donde inyectaremos el carrito)
    actions: @Composable () -> Unit
) {
    TopAppBar(
        modifier = modifier,
        title = { Text(text = title) },
        colors = TopAppBarDefaults.topAppBarColors(

            // Ejemplo de personalización de color de la barra
            containerColor = Color.White,
            titleContentColor = MaterialTheme.colorScheme.onSurface
        ),
        navigationIcon = {
            onBackClicked?.let { onClick ->
                IconButton(onClick = onClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Volver"
                    )
                }
            }
        },
        actions = {
            actions()
        }
    )
}