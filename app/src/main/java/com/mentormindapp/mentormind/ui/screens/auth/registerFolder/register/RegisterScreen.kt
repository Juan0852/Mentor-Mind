package com.mentormindapp.mentormind.ui.screens.auth.registerFolder.register

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.buttons.MMButtonType
import com.mentormindapp.mentormind.ui.components.buttons.MentorMindButton
import com.mentormindapp.mentormind.ui.components.passwordRulesInfoMenu.PasswordRulesInfoMenu
import com.mentormindapp.mentormind.ui.components.textFields.MentorMindPasswordTextField
import com.mentormindapp.mentormind.ui.components.textFields.MentorMindTextField
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.screens.auth.registerFolder.register.seeders.RegisterSeeders

@Composable
fun RegisterScreen(
    uiState: RegisterUiState,
    snackbarHostState: SnackbarHostState,
    onFullNameChanged: (String) -> Unit,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onConfirmPasswordChanged: (String) -> Unit,
    onPasswordRulesExpandedChange: (Boolean) -> Unit,
    onRegisterAction: () -> Unit,
    onBackToLoginClick: () -> Unit = {}
) {
    val form = uiState.form
    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            RegisterContent(
                uiState = uiState,
                form = form,
                onFullNameChanged = onFullNameChanged,
                onEmailChanged = onEmailChanged,
                onPasswordChanged = onPasswordChanged,
                onConfirmPasswordChanged = onConfirmPasswordChanged,
                onPasswordRulesExpandedChange = onPasswordRulesExpandedChange,
                onRegisterAction = onRegisterAction,
                onBackToLoginClick = onBackToLoginClick
            )
        }
    }
}

@Composable
private fun ColumnScope.RegisterContent(
    uiState: RegisterUiState,
    form: RegisterFormState,
    onFullNameChanged: (String) -> Unit,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onConfirmPasswordChanged: (String) -> Unit,
    onPasswordRulesExpandedChange: (Boolean) -> Unit,
    onRegisterAction: () -> Unit,
    onBackToLoginClick: () -> Unit
) {
    Image(
        painter = painterResource(R.drawable.mentor_mind_logo_recortado),
        contentDescription = "logo Mentor Mind",
        modifier = Modifier
            .padding(top = 32.dp, bottom = 20.dp)
            .size(160.dp)
    )

    Text(
        text = "CREA TU CUENTA",
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.secondary,
        modifier = Modifier.padding(bottom = 20.dp)
    )

    MentorMindTextField(
        value = form.fullName,
        onValueChange = onFullNameChanged,
        placeholder = "Nombre de usuario",
        error = form.fullNameError,
        leadingIcon = {
            Icon(
                painter = painterResource(id = R.drawable.ic_profile),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
        },
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(12.dp))

    MentorMindTextField(
        value = form.email,
        onValueChange = onEmailChanged,
        placeholder = "ejemplo@mentormind.com",
        error = form.emailError,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        leadingIcon = {
            Icon(
                painter = painterResource(id = R.drawable.ic_email),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
        },
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(12.dp))

    MentorMindPasswordTextField(
        value = form.password,
        onValueChange = onPasswordChanged,
        placeholder = "Contraseña",
        error = form.passwordError,
        leadingIcon = {
            Icon(
                painter = painterResource(id = R.drawable.ic_password),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
        },
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(12.dp))

    MentorMindPasswordTextField(
        value = form.confirmPassword,
        onValueChange = onConfirmPasswordChanged,
        placeholder = "Confirmar contraseña",
        error = form.confirmPasswordError,
        leadingIcon = {
            Icon(
                painter = painterResource(id = R.drawable.ic_password),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
        },
        modifier = Modifier.fillMaxWidth()
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp, bottom = 20.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        PasswordRulesInfoMenu(
            expanded = uiState.isPasswordRulesExpanded,
            onExpandRequest = { onPasswordRulesExpandedChange(true) },
            onDismissRequest = { onPasswordRulesExpandedChange(false) }
        )
        Text(
            text = "Ver requisitos de contraseña",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }

    MentorMindButton(
        text = if (uiState.isLoading) "Validando..." else "Siguiente paso",
        type = MMButtonType.Primary,
        modifier = Modifier.fillMaxWidth(),
        enabled = form.isFormValid && !uiState.isLoading,
        onClick = {
            onRegisterAction()
        }
    )

    Spacer(modifier = Modifier.weight(1f))

    Row(
        modifier = Modifier.padding(bottom = 32.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "¿Ya tienes una cuenta?",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = "Inicia sesión",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.clickable(onClick = onBackToLoginClick)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RegisterScreenPreview() {
    MentorMindTheme {
        RegisterScreen(
            uiState = RegisterSeeders.idle,
            snackbarHostState = SnackbarHostState(),
            onFullNameChanged = {},
            onEmailChanged = {},
            onPasswordChanged = {},
            onConfirmPasswordChanged = {},
            onPasswordRulesExpandedChange = {},
            onRegisterAction = {},
            onBackToLoginClick = {}
        )
    }
}
