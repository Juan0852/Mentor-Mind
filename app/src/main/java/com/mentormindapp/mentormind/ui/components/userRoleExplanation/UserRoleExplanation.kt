package com.mentormindapp.mentormind.ui.components.userRoleExplanation


import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme


@Composable
fun UserRoleExplanation(
    titleRol: String,
    descriptionRol: String,
    accentColor: Color, // Color unificado para título e icono
    iconRole: Painter
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant, // Usamos un color de borde más sutil
                shape = MaterialTheme.shapes.small
            ),
        shape = MaterialTheme.shapes.small,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface // Color de fondo estándar de Card
        )
    ) {
        Column(modifier = Modifier.padding(20.dp)) {

            // Título: Usa accentColor
            Text(
                text = titleRol,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleLarge,
                color = accentColor,
                modifier = Modifier
                    .padding(bottom = 12.dp)
                    .fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.Top
            ) {

                // Icono: Usa accentColor
                Icon(
                    painter = iconRole,
                    contentDescription = "Icono de Rol $titleRol",
                    tint = accentColor,
                    modifier = Modifier
                        .width(50.dp)
                        .height(45.dp)
                )

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = descriptionRol,
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyLarge, // Cambiado a bodyLarge para mejor contraste con el título
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(vertical = 2.dp).fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPanelRole() {
    MentorMindTheme {
        UserRoleExplanation(
            titleRol = "Profesor",
            descriptionRol = "1. Da tutorías\n2. Publica Proyectos\n3. Sube Material",
            accentColor = MaterialTheme.colorScheme.primary,
            iconRole = painterResource(id = R.drawable.ic_teacher)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPanelRole2() {
    MentorMindTheme {
        UserRoleExplanation(
            titleRol = "Estudiante",
            descriptionRol = "1. Recibe tutorías\n2. Sube de rangos\n3. Participa en proyectos",
            accentColor = MaterialTheme.colorScheme.secondary, // Un solo color
            iconRole = painterResource(id = R.drawable.ic_student)
        )
    }
}