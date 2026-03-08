package com.mentormindapp.mentormind.ui.screens.auth.registerFolder.registerRole

data class RegisterRoleFormState(
    val selectedRole: String? = null,
    val showTeacherUpload: Boolean = false,
    val hasAttachment: Boolean = false
)

object RegisterRoleValues {
    const val STUDENT = "student"
    const val TEACHER = "teacher"
}
