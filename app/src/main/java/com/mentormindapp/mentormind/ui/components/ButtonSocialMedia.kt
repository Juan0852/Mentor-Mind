package com.mentormindapp.mentormind.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme


@Composable
fun ButtonSocialMedia(
    modifier: Modifier = Modifier,
    icon: Painter
) {


    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {

            // El Botón Clickeable
            FilledTonalIconButton(
                onClick = { /*maquetacion PONERLO LUEGO*/ },
                modifier = Modifier
                    .size(56.dp), // Tamaño del círculo del botón
                colors = IconButtonDefaults.filledTonalIconButtonColors(MaterialTheme.colorScheme.surface)
            ) {
                // El Símbolo (Icono G o f)
                Icon(
                    painter = icon,
                    contentDescription = "Iniciar sesión con Google",
                    tint = MaterialTheme.colorScheme.primary, // Color verde azulado para el ícono
                    modifier = Modifier.size(28.dp) // Tamaño del ícono dentro del botón
                )
            }

    }
}

@Preview(showBackground = true)
@Composable
fun SocialLoginButtonPreview() {

    MentorMindTheme {
        ButtonSocialMedia(
            modifier = Modifier.padding(10.dp),
            icon = painterResource(R.drawable.icon_google)
        )
    }
}