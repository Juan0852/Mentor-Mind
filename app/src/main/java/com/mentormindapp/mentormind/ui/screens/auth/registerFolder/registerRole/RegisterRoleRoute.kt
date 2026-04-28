package com.mentormindapp.mentormind.ui.screens.auth.registerFolder.registerRole

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun RegisterRoleRoute(
    onStudentClick: () -> Unit = {},
    onTeacherClick: () -> Unit = {},
    onContinueClick: () -> Unit = {}
) {
    val viewModel: RegisterRoleViewModel = viewModel()
    val formState by viewModel.formState.collectAsState()

    RegisterRoleScreen(
        form = formState,
        onStudentSelected = {
            viewModel.onStudentClicked()
            onStudentClick()
        },
        onTeacherSelected = {
            viewModel.onTeacherClicked()
            onTeacherClick()
        },
        onAttachmentClick = viewModel::onAttachmentClick,
        onContinueClick = onContinueClick
    )
}
