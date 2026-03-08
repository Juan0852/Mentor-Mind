package com.mentormindapp.mentormind.ui.screens.auth.registerFolder.registerRole

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class RegisterRoleViewModel : ViewModel() {

    private val _formState = MutableStateFlow(RegisterRoleFormState())
    val formState = _formState.asStateFlow()

    fun onStudentClicked() {
        _formState.update { state ->
            state.copy(
                selectedRole = RegisterRoleValues.STUDENT,
                showTeacherUpload = false
            )
        }
    }

    fun onTeacherClicked() {
        _formState.update { state ->
            val nextShowTeacherUpload = !state.showTeacherUpload
            state.copy(
                selectedRole = RegisterRoleValues.TEACHER,
                showTeacherUpload = nextShowTeacherUpload
            )
        }
    }

    fun onAttachmentClick() {
        _formState.update { state ->
            state.copy(hasAttachment = !state.hasAttachment)
        }
    }
}
