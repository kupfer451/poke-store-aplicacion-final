package com.example.pokestore.model

enum class Role {
    ADMIN,
    USER,
    MANAGER,
    SUPPORT
}

data class LoginRequest(val email: String, val password: String)
data class RegisterRequest(val username: String, val email: String, val rut: String, val password: String)
data class AuthResponse(val success: Boolean, val message: String, val token: String?, val user: UserData?)
data class UserData(
    val id: String,
    val username: String,
    val email: String,
    val role: Role = Role.USER // Default to USER
)
