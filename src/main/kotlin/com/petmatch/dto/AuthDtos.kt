package com.petmatch.dto

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

data class SignupRequest(
    @field:NotBlank val name: String,
    val address: String? = null,
    @field:NotBlank val cpf: String,
    val profession: String? = null,
    @field:NotBlank val phone: String,
    @field:Email @field:NotBlank val email: String,
    @field:NotBlank val password: String
)

data class LoginRequest(
    @field:NotBlank val login: String,
    @field:NotBlank val password: String,
    val deviceId: String? = null,
    val trusted: Boolean? = null
)

data class RefreshRequest(
    @field:NotBlank val refreshToken: String
)

data class TokenResponse(
    val accessToken: String,
    val refreshToken: String,
    val expiresInSeconds: Long
)

data class UserResponse(
    val id: String,
    val name: String,
    val address: String?,
    val cpf: String,
    val profession: String?,
    val phone: String,
    val email: String,
    val createdAt: String
)

data class UserUpdateRequest(
    val name: String? = null,
    val address: String? = null,
    val profession: String? = null,
    val phone: String? = null,
    val email: String? = null
)

data class PreferencesRequest(
    val theme: String? = null,
    val fontSize: String? = null,
    val highContrast: Boolean? = null
)

data class TrustedDeviceRequest(
    @field:NotBlank val deviceId: String,
    val trusted: Boolean = true
)
