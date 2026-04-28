package com.mentormindapp.mentormind.ui.components.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.window.Dialog
import com.mentormindapp.mentormind.ui.components.buttons.MMButtonType
import com.mentormindapp.mentormind.ui.components.buttons.MentorMindButton
import com.mentormindapp.mentormind.ui.components.textFields.MentorMindTextField
import com.mentormindapp.mentormind.ui.components.uploadAttachmentBox.UploadAttachmentBox
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.NeutralWhite
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun ProfileEditDialog(
    username: String,
    profileImageUrl: String,
    usernameError: String?,
    hasChanges: Boolean,
    onUsernameChanged: (String) -> Unit,
    onProfileImageClick: () -> Unit,
    onDismissRequest: () -> Unit,
    onSaveClick: () -> Unit
) {
    Dialog(onDismissRequest = onDismissRequest) {
        Card(
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = NeutralWhite)
        ) {
            Column(
                modifier = Modifier.padding(Spacing.L),
                verticalArrangement = Arrangement.spacedBy(Spacing.M)
            ) {
                Text(
                    text = "EDITAR PERFIL",
                    modifier = Modifier.fillMaxWidth(),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )

                MentorMindTextField(
                    value = username,
                    onValueChange = onUsernameChanged,
                    placeholder = "Nombre de usuario",
                    error = usernameError
                )

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(Spacing.XS)
                ) {
                    Text(
                        text = "IMAGEN DE PERFIL",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    UploadAttachmentBox(
                        hasFile = profileImageUrl.isNotBlank(),
                        modifier = Modifier.fillMaxWidth(),
                        onClick = onProfileImageClick
                    )
                }

                if (!hasChanges) {
                    Text(
                        text = "Haz un cambio si quieres guardar. Si no, puedes cancelar.",
                        modifier = Modifier.fillMaxWidth(),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.S)
                ) {
                    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                        val buttonWidth = (maxWidth - Spacing.S) / 2

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(Spacing.S)
                        ) {
                            MentorMindButton(
                                text = "Cancelar",
                                type = MMButtonType.Secondary,
                                modifier = Modifier.width(buttonWidth),
                                onClick = onDismissRequest
                            )

                            MentorMindButton(
                                text = "Guardar",
                                type = MMButtonType.Primary,
                                modifier = Modifier.width(buttonWidth),
                                enabled = username.isNotBlank() && hasChanges,
                                onClick = onSaveClick
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProfileEditDialogPreview() {
    MentorMindTheme {
        ProfileEditDialog(
            username = "CuentaEjemplo",
            profileImageUrl = "https://example.com/avatar.png",
            usernameError = null,
            hasChanges = false,
            onUsernameChanged = {},
            onProfileImageClick = {},
            onDismissRequest = {},
            onSaveClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ProfileEditDialogErrorPreview() {
    MentorMindTheme {
        ProfileEditDialog(
            username = "JuanitoActualizado",
            profileImageUrl = "https://example.com/avatar.png",
            usernameError = "Este username ya está en uso",
            hasChanges = true,
            onUsernameChanged = {},
            onProfileImageClick = {},
            onDismissRequest = {},
            onSaveClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ProfileEditDialogNoChangesPreview() {
    MentorMindTheme {
        ProfileEditDialog(
            username = "CuentaEjemplo",
            profileImageUrl = "",
            usernameError = null,
            hasChanges = false,
            onUsernameChanged = {},
            onProfileImageClick = {},
            onDismissRequest = {},
            onSaveClick = {}
        )
    }
}
