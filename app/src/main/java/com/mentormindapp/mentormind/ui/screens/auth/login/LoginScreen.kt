package com.mentormindapp.mentormind.ui.screens.auth.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.buttons.MMButtonType
import com.mentormindapp.mentormind.ui.components.buttons.MentorMindButton
import com.mentormindapp.mentormind.ui.components.buttons.SocialMediaButton
import com.mentormindapp.mentormind.ui.components.passwordRulesInfoMenu.PasswordRulesInfoMenu
import com.mentormindapp.mentormind.ui.components.textDivider.TextDivider
import com.mentormindapp.mentormind.ui.components.textFields.MentorMindPasswordTextField
import com.mentormindapp.mentormind.ui.components.textFields.MentorMindTextField
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@Composable
fun LoginScreen(
    onLoginClick: () -> Unit = {},
    onForgotPasswordClick: () -> Unit = {},
    onGoogleClick: () -> Unit = {},
    onFacebookClick: () -> Unit = {},
    onRegisterClick: () -> Unit = {},
    viewModel: LoginViewModel = viewModel()
) {
    val uiState = viewModel.uiState.collectAsState().value
    val form = uiState.form
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                is LoginUiEvent.ShowSnackbar -> snackbarHostState.showSnackbar(event.message)
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        LoginScreenContent(
            form = form,
            isLoading = uiState.isLoading,
            isPasswordRulesExpanded = uiState.isPasswordRulesExpanded,
            onEmailChange = viewModel::onEmailChanged,
            onPasswordChange = viewModel::onPasswordChanged,
            onLoginClick = {
                if (viewModel.onLoginClicked()) {
                    onLoginClick()
                    viewModel.onLoginNavigationHandled()
                }
            },
            onPasswordRulesExpand = { viewModel.onPasswordRulesExpandedChange(true) },
            onPasswordRulesDismiss = { viewModel.onPasswordRulesExpandedChange(false) },
            onForgotPasswordClick = onForgotPasswordClick,
            onGoogleClick = onGoogleClick,
            onFacebookClick = onFacebookClick,
            onRegisterClick = onRegisterClick,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
private fun LoginScreenContent(
    form: LoginFormState,
    isLoading: Boolean,
    isPasswordRulesExpanded: Boolean,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    onPasswordRulesExpand: () -> Unit,
    onPasswordRulesDismiss: () -> Unit,
    onForgotPasswordClick: () -> Unit,
    onGoogleClick: () -> Unit,
    onFacebookClick: () -> Unit,
    onRegisterClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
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
            text = "INICIA SESIÓN",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        MentorMindTextField(
            value = form.email,
            onValueChange = onEmailChange,
            placeholder = "Correo electrónico",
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

        Spacer(modifier = Modifier.height(16.dp))

        MentorMindPasswordTextField(
            value = form.password,
            onValueChange = onPasswordChange,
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

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 1.dp, bottom = 25.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        )
        {
            PasswordRulesInfoMenu(
                expanded = isPasswordRulesExpanded,
                onExpandRequest = onPasswordRulesExpand,
                onDismissRequest = onPasswordRulesDismiss
            )

            Text(
                text = "¿Olvidaste tu contraseña?",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.clickable(onClick = onForgotPasswordClick)
            )
        }

        MentorMindButton(
            text = if (isLoading) "Ingresando..." else "Ingresar",
            type = MMButtonType.Primary,
            modifier = Modifier.fillMaxWidth(),
            enabled = form.isFormValid && !isLoading,
            onClick = onLoginClick
        )

        TextDivider(
            text = "O inicia sesión con",
            modifier = Modifier.padding(vertical = 24.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            SocialMediaButton(
                icon = painterResource(id = R.drawable.ic_google),
                contentDescription = "Google",
                size = 56.dp
            ) { onGoogleClick() }
            Spacer(modifier = Modifier.width(16.dp))
            SocialMediaButton(
                icon = painterResource(id = R.drawable.ic_facebook),
                contentDescription = "Facebook",
                size = 56.dp
            ) { onFacebookClick() }
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.padding(bottom = 32.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "¿No tienes una cuenta?",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "CREA UNA!",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.clickable(onClick = onRegisterClick)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    MentorMindTheme {
        LoginScreenContent(
            form = LoginFormState(
                email = "usuario@correo.com",
                password = "Pass@1234"
            ),
            isLoading = false,
            isPasswordRulesExpanded = false,
            onEmailChange = {},
            onPasswordChange = {},
            onLoginClick = {},
            onPasswordRulesExpand = {},
            onPasswordRulesDismiss = {},
            onForgotPasswordClick = {},
            onGoogleClick = {},
            onFacebookClick = {},
            onRegisterClick = {},
            modifier = Modifier
        )
    }
}
