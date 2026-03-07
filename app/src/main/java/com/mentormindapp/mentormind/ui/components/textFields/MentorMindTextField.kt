package com.mentormindapp.mentormind.ui.components.textFields

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@Composable
fun MentorMindTextField(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    error: String? = null,
    enabled: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
) {
    val disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.75f)

    OutlinedTextField(
        // --- Estado y comportamiento ---
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        enabled = enabled,
        keyboardOptions = keyboardOptions,
        visualTransformation = visualTransformation,
        leadingIcon = leadingIcon, //Este parametro se dejara aca pensando en el futuro textfield de contraseñas
        trailingIcon = trailingIcon,
        isError = error != null,
        singleLine = true,

        // --- Estilo del texto ingresado ---
        textStyle = TextStyle(
            textAlign = TextAlign.Left
            // aquí puedes añadir fontSize o typography
        ),

        // --- Placeholder (tiene su propio estilo) ---
        placeholder = {
            Text(
                text = placeholder,
                textAlign = TextAlign.Left,
                modifier = Modifier.fillMaxWidth()
            )
        },

        // --- Texto de error debajo ---
        supportingText = {
            if (error != null) {
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },

        // --- BORDES Y COLORES ---
        shape = MaterialTheme.shapes.large,

        colors = OutlinedTextFieldDefaults.colors(
            // Texto
            focusedTextColor = MaterialTheme.colorScheme.onBackground,
            unfocusedTextColor = MaterialTheme.colorScheme.onBackground,
            disabledTextColor = disabledContentColor,

            // Bordes
            focusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
            disabledBorderColor = MaterialTheme.colorScheme.outlineVariant,

            // Error
            errorBorderColor = MaterialTheme.colorScheme.error,

            // Contenedor (fondo)
            focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            disabledContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            errorContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,

            // Placeholder, cursor e iconos
            focusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
            unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
            disabledPlaceholderColor = disabledContentColor,
            focusedLeadingIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
            unfocusedLeadingIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
            disabledLeadingIconColor = disabledContentColor,
            focusedTrailingIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
            unfocusedTrailingIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
            disabledTrailingIconColor = disabledContentColor,
            cursorColor = MaterialTheme.colorScheme.primary,
        )
    )
}

@Preview(showBackground = true, name = "MentorMind TextFields")
@Composable
fun MentorMindTextFieldPreview() {
    MentorMindTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Campo vacío con placeholder
            MentorMindTextField(
                value = "",
                onValueChange = {},
                placeholder = "Correo electrónico"
            )

            // 2. Campo con texto y leading icon
            MentorMindTextField(
                value = "texto@ejemplo.com",
                onValueChange = {},
                placeholder = "Correo electrónico",
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_email),
                        contentDescription = "Email Icon"
                    )
                }
            )

            // 3. Campo con error
            MentorMindTextField(
                value = "texto-invalido",
                onValueChange = {},
                placeholder = "Correo electrónico",
                error = "El correo no es válido",
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_email),
                        contentDescription = "Email Icon"
                    )
                }
            )

            // 4. Campo deshabilitado
            MentorMindTextField(
                value = "disabled@text.com",
                onValueChange = {},
                placeholder = "Correo electrónico",
                enabled = false,
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_email),
                        contentDescription = "Email Icon"
                    )
                }
            )
        }
    }
}
