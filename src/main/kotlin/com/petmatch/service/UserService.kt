package com.petmatch.service

import com.petmatch.dto.PreferencesRequest
import com.petmatch.dto.TrustedDeviceRequest
import com.petmatch.dto.UserResponse
import com.petmatch.dto.UserUpdateRequest
import com.petmatch.model.FontSizePreference
import com.petmatch.model.ThemePreference
import com.petmatch.repository.TrustedDeviceRepository
import com.petmatch.repository.UserPreferencesRepository
import com.petmatch.repository.UserRepository
import com.petmatch.util.enumValueOrNull
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class UserService(
    private val userRepository: UserRepository,
    private val preferencesRepository: UserPreferencesRepository,
    private val trustedDeviceRepository: TrustedDeviceRepository
) {
    fun getUser(userId: UUID): UserResponse {
        val user = userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        return user.toResponse()
    }

    fun updateUser(userId: UUID, request: UserUpdateRequest): UserResponse {
        val user = userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        request.name?.let { user.name = it }
        request.address?.let { user.address = it }
        request.profession?.let { user.profession = it }
        request.phone?.let { user.phone = it }
        request.email?.let { user.email = it }
        return userRepository.save(user).toResponse()
    }

    fun updatePreferences(userId: UUID, request: PreferencesRequest) {
        val prefs = preferencesRepository.findByUserId(userId)
            ?: throw NoSuchElementException("Preferências não encontradas")
        request.theme?.let { prefs.theme = enumValueOrNull<ThemePreference>(it) ?: prefs.theme }
        request.fontSize?.let { prefs.fontSize = enumValueOrNull<FontSizePreference>(it) ?: prefs.fontSize }
        request.highContrast?.let { prefs.highContrast = it }
        preferencesRepository.save(prefs)
    }

    fun saveTrustedDevice(userId: UUID, request: TrustedDeviceRequest) {
        val device = trustedDeviceRepository.findByUserIdAndDeviceId(userId, request.deviceId).orElse(null)
        if (device == null) {
            val user = userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
            trustedDeviceRepository.save(
                com.petmatch.model.TrustedDevice(user = user, deviceId = request.deviceId, trusted = request.trusted)
            )
        } else {
            device.trusted = request.trusted
            trustedDeviceRepository.save(device)
        }
    }

    fun deleteTrustedDevice(userId: UUID, deviceId: String) {
        val device = trustedDeviceRepository.findByUserIdAndDeviceId(userId, deviceId)
            .orElseThrow { NoSuchElementException("Dispositivo não encontrado") }
        trustedDeviceRepository.delete(device)
    }

    private fun com.petmatch.model.User.toResponse() = UserResponse(
        id = id.toString(),
        name = name,
        address = address,
        cpf = cpf,
        profession = profession,
        phone = phone,
        email = email,
        createdAt = createdAt.toString()
    )
}
