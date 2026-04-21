package com.mentormindapp.mentormind.ui.components.publish

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.ui.screens.publish.PublishFormState
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun PublishDescriptionInput(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    maxCharacters: Int = PublishFormState.DESCRIPTION_MAX_CHARACTERS
) {
    PublishBoxContainer(
        modifier = modifier,
        height = 360.dp,
        color = PublishBoxColor.Blue
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(Spacing.S)
        ) {
            BasicTextField(
                value = value,
                onValueChange = { text -> onValueChange(text.take(maxCharacters)) },
                modifier = Modifier.fillMaxSize(),
                textStyle = MaterialTheme.typography.bodyLarge.copy(
                    color = MaterialTheme.colorScheme.onSurface
                ),
                decorationBox = { innerTextField ->
                    if (value.isBlank()) {
                        Column {
                            Text(
                                text = "Texto",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Text(
                                text = "Mira el nuevo curso que pensé para aprender un poco de Data Science. Está dividido en 4 etapas y empieza desde lo más básico...",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    innerTextField()
                }
            )

            Text(
                text = "${value.length}/$maxCharacters",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.align(Alignment.BottomEnd)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PublishDescriptionInputPreview() {
    MentorMindTheme {
        PublishDescriptionInput(
            value = "",
            onValueChange = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}
