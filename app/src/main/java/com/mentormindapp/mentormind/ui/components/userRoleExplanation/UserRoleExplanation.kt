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
    titleRolColor: Color,
    iconRole: Painter,
    iconRoleColor: Color
) {

// 1. Contenedor Card (Fondo blanco, esquinas redondeadas, sombra)
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp, // Grosor del delineado
                color = MaterialTheme.colorScheme.onBackground, // Color del delineado
                shape = MaterialTheme.shapes.small // Usamos la misma forma
            ),
        shape = MaterialTheme.shapes.small,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.onSecondary // Usa el color de fondo de tu tema
        )

    ) {
        // Contenido dentro de la tarjeta (Organizado en Columna Vertical)
        Column(modifier = Modifier.padding(20.dp)) {

            // 2. Título "Profesor"
            Text(
                text = titleRol,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleLarge,
                color = titleRolColor,
                modifier = Modifier
                    .padding(bottom = 12.dp)
                    .fillMaxWidth()
            )

            // 3. Cuerpo: Row (Organizador Horizontal para Icono + Lista)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp), // Espacio entre elementos
                verticalAlignment = Alignment.Top // Alinea el contenido al inicio
            ) {

                // 4. Ícono del Maletín
                Icon(
                    painter = iconRole, // Usamos un ícono de Material Design por simplicidad
                    contentDescription = "Icono de Rol Profesor",
                    tint = iconRoleColor,
                    modifier = Modifier
                        .width(50.dp)
                        .height(45.dp)
                )

                // 5. Descripcion (Organizado en otra Columna Vertical)
                Column(
                    // Ocupa el espacio restante
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = descriptionRol,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(vertical = 2.dp)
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
            descriptionRol = " 1. Da tutorias\n 2. Publica Proyectos\n 3. Sube Material ",
            titleRolColor = MaterialTheme.colorScheme.primary,
            iconRole = painterResource(id = R.drawable.ic_teacher),
            iconRoleColor = MaterialTheme.colorScheme.primary
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPanelRole2() {
    MentorMindTheme {
        UserRoleExplanation(
            titleRol = "Estudiante",
            descriptionRol = " 1. Recibe tutorias\n 2. Sube de rangos\n 3. Participa en proyectos ",
            titleRolColor = MaterialTheme.colorScheme.secondary,
            iconRole = painterResource(id = R.drawable.ic_student),
            iconRoleColor = MaterialTheme.colorScheme.secondary
        )
    }
}