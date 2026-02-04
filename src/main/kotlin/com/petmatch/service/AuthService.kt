package com.petmatch.service

import com.petmatch.dto.LoginRequest
import com.petmatch.dto.SignupRequest
import com.petmatch.dto.TokenResponse
import com.petmatch.model.RefreshToken
import com.petmatch.model.User
import com.petmatch.model.UserPreferences
import com.petmatch.model.Wallet
import com.petmatch.config.JwtProperties
import com.petmatch.repository.RefreshTokenRepository
import com.petmatch.repository.TrustedDeviceRepository
import com.petmatch.repository.UserPreferencesRepository
import com.petmatch.repository.UserRepository
import com.petmatch.repository.WalletRepository
import com.petmatch.security.JwtService
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.OffsetDateTime

@Service
class AuthService(
    private val userRepository: UserRepository,
    private val preferencesRepository: UserPreferencesRepository,
    private val trustedDeviceRepository: TrustedDeviceRepository,
    private val walletRepository: WalletRepository,
    private val refreshTokenRepository: RefreshTokenRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtService: JwtService,
    private val jwtProperties: JwtProperties
) {
    @Transactional
    fun signup(request: SignupRequest): TokenResponse {
        if (userRepository.existsByEmail(request.email)) {
            throw IllegalArgumentException("Email já cadastrado")
        }
        if (userRepository.existsByPhone(request.phone)) {
            throw IllegalArgumentException("Telefone já cadastrado")
        }
        if (userRepository.existsByCpf(request.cpf)) {
            throw IllegalArgumentException("CPF já cadastrado")
        }
        val user = User(
            name = request.name,
            address = request.address,
            cpf = request.cpf,
            profession = request.profession,
            phone = request.phone,
            email = request.email,
            passwordHash = passwordEncoder.encode(request.password)
        )
        val saved = userRepository.save(user)
        preferencesRepository.save(UserPreferences(user = saved))
        walletRepository.save(Wallet(user = saved))
        return issueTokens(saved)
    }

    @Transactional
    fun login(request: LoginRequest): TokenResponse {
        val user = userRepository.findByEmail(request.login)
            .or { userRepository.findByPhone(request.login) }
            .orElseThrow { IllegalArgumentException("Credenciais inválidas") }
        if (!passwordEncoder.matches(request.password, user.passwordHash)) {
            throw IllegalArgumentException("Credenciais inválidas")
        }
        if (request.deviceId != null) {
            val device = trustedDeviceRepository.findByUserIdAndDeviceId(user.id!!, request.deviceId)
                .orElse(null)
            if (device == null) {
                trustedDeviceRepository.save(
                    com.petmatch.model.TrustedDevice(
                        user = user,
                        deviceId = request.deviceId,
                        trusted = request.trusted ?: false
                    )
                )
            } else {
                device.trusted = request.trusted ?: device.trusted
                trustedDeviceRepository.save(device)
            }
        }
        return issueTokens(user)
    }

    @Transactional
    fun refresh(refreshToken: String): TokenResponse {
        val stored = refreshTokenRepository.findByToken(refreshToken)
            .orElseThrow { IllegalArgumentException("Refresh token inválido") }
        if (stored.revoked || stored.expiresAt.isBefore(OffsetDateTime.now())) {
            throw IllegalArgumentException("Refresh token expirado")
        }
        return issueTokens(stored.user)
    }

    private fun issueTokens(user: User): TokenResponse {
        refreshTokenRepository.deleteByUserId(user.id!!)
        val access = jwtService.generateAccessToken(user.id!!)
        val refresh = jwtService.generateRefreshToken(user.id!!)
        refreshTokenRepository.save(
            RefreshToken(
                user = user,
                token = refresh,
                expiresAt = OffsetDateTime.now().plusDays(jwtProperties.refreshTtlDays)
            )
        )
        return TokenResponse(access, refresh, jwtService.getAccessTtlSeconds())
    }
}
