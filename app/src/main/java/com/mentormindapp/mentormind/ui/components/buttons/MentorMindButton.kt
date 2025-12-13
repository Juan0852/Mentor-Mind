package com.mentormindapp.mentormind.ui.components.buttons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@Composable
fun MentorMindButton(
    text: String,
    type: MMButtonType,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    // -- Colores cuando el botón está ON --
    val enabledContainer = when (type) {
        MMButtonType.Primary -> MaterialTheme.colorScheme.primary
        MMButtonType.Secondary -> MaterialTheme.colorScheme.secondary
        MMButtonType.Tertiary -> MaterialTheme.colorScheme.tertiary
    }

    val enabledContent = when (type) {
        MMButtonType.Primary -> MaterialTheme.colorScheme.onPrimary
        MMButtonType.Secondary -> MaterialTheme.colorScheme.onSecondary
        MMButtonType.Tertiary -> MaterialTheme.colorScheme.onTertiary
    }

    // -- Colores cuando está OFF (todos iguales) --
    val disabledContainer = MaterialTheme.colorScheme.surfaceVariant // gris suave
    val disabledContent = MaterialTheme.colorScheme.onSurfaceVariant // gris oscuro

    val colors = ButtonDefaults.buttonColors(
        containerColor = enabledContainer,
        contentColor = enabledContent,

        // estado apagado universal
        disabledContainerColor = disabledContainer,
        disabledContentColor = disabledContent
    )

    Button(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        shape = MaterialTheme.shapes.extraLarge,
        colors = colors
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MentorMindButtonPreview() {
    MentorMindTheme {    // Usa el theme que creaste
        Column(
            modifier = Modifier
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            MentorMindButton(
                text = "Primary",
                type = MMButtonType.Primary,
                onClick = {}
            )

            MentorMindButton(
                text = "Secondary",
                type = MMButtonType.Secondary,
                onClick = {}
            )

            MentorMindButton(
                text = "Tertiary",
                type = MMButtonType.Tertiary,
                onClick = {}
            )

            MentorMindButton(
                text = "Disabled",
                type = MMButtonType.Primary,
                enabled = false,
                onClick = {}
            )
        }
    }
}