package com.mentormindapp.mentormind.ui.screens.auth.registerFolder.registerRole.seeders

import com.mentormindapp.mentormind.ui.screens.auth.registerFolder.registerRole.RegisterRoleFormState
import com.mentormindapp.mentormind.ui.screens.auth.registerFolder.registerRole.RegisterRoleValues

object RegisterRoleSeeders {
    val idle = RegisterRoleFormState()
    val teacherSelected = RegisterRoleFormState(
        selectedRole = RegisterRoleValues.TEACHER,
        showTeacherUpload = true,
        hasAttachment = false
    )
}
