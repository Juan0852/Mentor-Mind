package com.mentormindapp.mentormind.ui.screens.auth.login.seeders

import com.mentormindapp.mentormind.ui.screens.auth.login.LoginFormState
import com.mentormindapp.mentormind.ui.screens.auth.login.LoginUiState

object LoginSeeders {
    val idle = LoginUiState()
    val filled = LoginUiState(
        form = LoginFormState(
            email = "cuenta@mentormind.com",
            password = "Password123!"
        )
    )
}
