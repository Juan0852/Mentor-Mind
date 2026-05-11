package com.mentormindapp.mentormind.ui.screens.auth.registerFolder.register.seeders

import com.mentormindapp.mentormind.ui.screens.auth.registerFolder.register.RegisterFormState
import com.mentormindapp.mentormind.ui.screens.auth.registerFolder.register.RegisterUiState

object RegisterSeeders {
    val idle = RegisterUiState()
    val filled = RegisterUiState(
        form = RegisterFormState(
            username = "CuentaEjemplo",
            email = "cuenta@mentormind.com",
            password = "Password123!",
            confirmPassword = "Password123!"
        )
    )
}
