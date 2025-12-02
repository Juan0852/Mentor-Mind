package com.mentormindapp.mentormind.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.domain.model.GameCardUiModel
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@Composable
fun GameCard(
    model: GameCardUiModel, // ¡Solo acepta el modelo de UI!
    onClick: () -> Unit
) {
    // Usamos Row para la disposición horizontal del componente
    Row(

        // Modificador que aplica el clic
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // 1. IMAGEN (Izquierda)
        // Componente para cargar la imagen (ej: el componente Image de Compose)
        Image(
            // Carga la imagen directamente desde el ID de recurso
            painter = painterResource(id = model.image),
            contentDescription = "Cover for ${model.title}",
            modifier = Modifier
                .size(100.dp, 150.dp)
                .clip(MaterialTheme.shapes.extraSmall),
            contentScale = ContentScale.Crop
        )

        Spacer(Modifier.width(16.dp))

        // 2. TEXTO Y DETALLES (Derecha)
        Column {
            Text(text = model.title, style = MaterialTheme.typography.titleSmall.copy(MaterialTheme.colorScheme.onTertiary))
            Text(text = "Por ${model.authorName}", style = MaterialTheme.typography.labelSmall.copy(MaterialTheme.colorScheme.onTertiary))

            Spacer(Modifier.height(8.dp))

            // Fila para el logo de tecnología y el precio
            Row(verticalAlignment = Alignment.CenterVertically) {

                // Logo/Tecnología (C++)
                Image(
                    painter = painterResource(id = model.technologyIcon), // Carga directa del Int
                    contentDescription = "Icono de tecnología ${model.technologyText}",
                    modifier = Modifier.size(24.dp) // Tamaño adecuado para un icono
                )

                Spacer(Modifier.width(8.dp))

                // Precio formateado (¡ya listo para mostrar!)
                Text(text = model.formattedPrice, style = MaterialTheme.typography.labelSmall.copy(MaterialTheme.colorScheme.onTertiary))
            }
        }
    }
}
