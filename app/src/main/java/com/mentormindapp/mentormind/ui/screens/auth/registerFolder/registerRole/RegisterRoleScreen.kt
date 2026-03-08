package com.mentormindapp.mentormind.ui.screens.auth.registerFolder.registerRole

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.buttons.MMButtonType
import com.mentormindapp.mentormind.ui.components.buttons.MentorMindButton
import com.mentormindapp.mentormind.ui.components.roleSelectionOption.RoleSelectionOption
import com.mentormindapp.mentormind.ui.components.uploadAttachmentBox.UploadAttachmentBox
import com.mentormindapp.mentormind.ui.theme.HorizontalSpacerS
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.VerticalSpacerXS

@Composable
fun RegisterRoleScreen(
    onStudentClick: () -> Unit = {},
    onTeacherClick: () -> Unit = {},
    onContinueClick: () -> Unit = {},
    viewModel: RegisterRoleViewModel = viewModel()
) {
    val form = viewModel.formState.collectAsState().value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.mentor_mind_logo_recortado),
            contentDescription = "logo Mentor Mind",
            modifier = Modifier
                .padding(top = 48.dp, bottom = 24.dp)
                .size(200.dp)
        )

        Text(
            text = "SELECCIONA TU ROL",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            RoleSelectionOption(
                icon = painterResource(id = R.drawable.ic_student),
                label = "Estudiante",
                modifier = Modifier.weight(1f),
                isSelected = form.selectedRole == RegisterRoleValues.STUDENT,
                onClick = {
                    viewModel.onStudentClicked()
                    onStudentClick()
                }
            )

            HorizontalSpacerS()

            RoleSelectionOption(
                icon = painterResource(id = R.drawable.ic_teacher),
                label = "Profesor",
                modifier = Modifier.weight(1f),
                isSelected = form.selectedRole == RegisterRoleValues.TEACHER,
                onClick = {
                    viewModel.onTeacherClicked()
                    onTeacherClick()
                }
            )
        }

        if (form.showTeacherUpload) {
            Spacer(modifier = Modifier.height(20.dp))

            UploadAttachmentBox(
                hasFile = form.hasAttachment,
                onClick = {
                    viewModel.onAttachmentClick()
                }
            )

            VerticalSpacerXS()

            Text(
                text = "Sube tu currículum o adjunta tus certificaciones.\nTu perfil quedará pendiente de revisión.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        MentorMindButton(
            text = "Continuar",
            type = MMButtonType.Primary,
            modifier = Modifier.fillMaxWidth(),
            enabled = form.selectedRole != null,
            onClick = onContinueClick
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RegisterRoleScreenPreview() {
    MentorMindTheme {
        RegisterRoleScreen(
            onStudentClick = {},
            onTeacherClick = {},
            onContinueClick = {}
        )
    }
}
