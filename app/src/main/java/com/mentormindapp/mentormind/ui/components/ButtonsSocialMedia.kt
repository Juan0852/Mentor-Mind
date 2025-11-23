package com.mentormindapp.mentormind.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R


// --- Datos para los 2 botones ---
// Formato: (URL, IconID, ContentDescription)
val SOCIAL_ICONS_DATA = listOf(
    Triple("https://accounts.google.com/", R.drawable.icon_google, "Iniciar sesión con Google"),
    Triple("https://facebook.com", R.drawable.icon_facebook, "Iniciar sesión con Facebook")
)

// --- Función Auxiliar ---
private fun openUrl(context: Context, url: String) {
    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
}


@Composable
fun ButtonsSocialMedia(
    modifier: Modifier = Modifier,
    spacing: Dp = 16.dp // Espacio entre los botones (cambiarlo)
) {
    val context = LocalContext.current

    Row(
        modifier = modifier, // Puedes quitar fillMaxWidth() si quieres que la Row se ajuste al contenido
        horizontalArrangement = Arrangement.spacedBy(spacing, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Itera sobre los datos para crear cada botón
        SOCIAL_ICONS_DATA.forEach { (url, iconId, description) ->
            // El Botón Clickeable
            IconButton(
                onClick = { openUrl(context, url) },
                modifier = Modifier
                    .size(56.dp) // Tamaño del círculo del botón
                    // Diseño: Fondo gris claro y forma circular
                    //cambiar por materialtheme
                    .background(Color(0xFFFEEEBEB), shape = CircleShape)
            ) {
                // El Símbolo (Icono G o f)
                Icon(
                    painter = painterResource(id = iconId),
                    contentDescription = description,
                    //cambiar por materialtheme
                    tint = Color(0xFF3EB0B0), // Color verde azulado para el ícono
                    modifier = Modifier.size(28.dp) // Tamaño del ícono dentro del botón
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SocialLoginButtonsPreview() {

    MaterialTheme {
        ButtonsSocialMedia(modifier = Modifier.padding(20.dp))
    }
}