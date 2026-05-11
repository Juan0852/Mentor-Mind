package com.mentormindapp.mentormind.ui.screens.profile.enums

enum class ProfileErrorType(
    val title: String,
    val message: String
) {
    Unauthorized(
        title = "Sesión expirada",
        message = "Vuelve a iniciar sesión para ver tu perfil."
    ),
    Forbidden(
        title = "Acceso denegado",
        message = "No tienes permisos para ver este perfil."
    ),
    NotFound(
        title = "Perfil no encontrado",
        message = "Este perfil no existe o todavía no está disponible."
    ),
    Deactivated(
        title = "Cuenta desactivada",
        message = "Esta cuenta no puede mostrarse como un perfil normal."
    ),
    Unknown(
        title = "No se pudo cargar el perfil",
        message = "Intenta nuevamente en un momento."
    )
}
