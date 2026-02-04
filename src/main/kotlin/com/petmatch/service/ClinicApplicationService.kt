package com.petmatch.service

import com.petmatch.dto.ApplicationStatusResponse
import com.petmatch.dto.ClinicApplicationRequest
import com.petmatch.model.ClinicApplication
import com.petmatch.repository.ClinicApplicationRepository
import com.petmatch.repository.UserRepository
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class ClinicApplicationService(
    private val clinicApplicationRepository: ClinicApplicationRepository,
    private val userRepository: UserRepository
) {
    fun create(userId: UUID, request: ClinicApplicationRequest): ApplicationStatusResponse {
        val user = userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        val saved = clinicApplicationRepository.save(
            ClinicApplication(
                user = user,
                name = request.name,
                logoUrl = request.logoUrl,
                cnpj = request.cnpj,
                technicalManager = request.technicalManager,
                crmv = request.crmv,
                specialties = request.specialties.joinToString(","),
                description = request.description,
                phone = request.phone,
                showPhone = request.showPhone,
                hours = request.hours,
                emergency24h = request.emergency24h,
                acceptsEmergency = request.acceptsEmergency,
                neighborhood = request.neighborhood,
                location = request.location,
                photos = request.photos.joinToString(","),
                privacyConsent = request.privacyConsent,
                status = "PENDING"
            )
        )
        return ApplicationStatusResponse(saved.id.toString(), saved.status)
    }
}
