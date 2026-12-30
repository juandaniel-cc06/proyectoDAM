package com.teachingexplorer.app.data.model

// Roles que devuelve el servidor.
enum class Rol(val valor: String) {
    ESTUDIANTE("ROLE_ESTUDIANTE"),
    PROFESOR("ROLE_PROFESOR"),
    ADMIN("ROLE_ADMIN");

    companion object {
        // Devuelve null si el texto no corresponde a ningún rol conocido.
        fun desde(valor: String?): Rol? = entries.firstOrNull { it.valor == valor }
    }
}

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val token: String,
    val rol: String
)

data class RegisterRequest(
    val nombre: String,
    val email: String,
    val password: String,
    val rol: String,
    // basico, pro o premium y solo para profesores.
    val plan: String? = null
)

data class UsuarioResponse(
    val id: Int,
    val nombre: String,
    val email: String,
    val rol: String
)

// Cambios que el administrador hace sobre una cuenta
data class UsuarioUpdateRequest(
    val nombre: String,
    val email: String,
    val rol: String,
    val activo: Boolean
)