package com.petmatch.service

import com.petmatch.dto.ConditionResponse
import com.petmatch.dto.HealthCardRequest
import com.petmatch.dto.HealthCardResponse
import com.petmatch.dto.VaccineResponse
import com.petmatch.model.Condition
import com.petmatch.model.HealthCard
import com.petmatch.model.Vaccine
import com.petmatch.repository.HealthCardRepository
import com.petmatch.repository.PetRepository
import org.springframework.stereotype.Service
import java.time.LocalDate
import java.util.UUID

@Service
class HealthCardService(
    private val petRepository: PetRepository,
    private val healthCardRepository: HealthCardRepository
) {
    fun upsert(petId: UUID, request: HealthCardRequest): HealthCardResponse {
        val pet = petRepository.findById(petId).orElseThrow { NoSuchElementException("Pet não encontrado") }
        val healthCard = healthCardRepository.findByPetId(petId) ?: HealthCard(pet = pet)
        healthCard.birthDate = request.birthDate?.let { LocalDate.parse(it) }
        healthCard.isEstimatedDate = request.isEstimatedDate
        healthCard.isCastrated = request.isCastrated
        healthCard.hasMicrochip = request.hasMicrochip
        healthCard.microchipCode = request.microchipCode
        healthCard.address = request.address
        healthCard.vaccines.clear()
        request.vaccines.forEach {
            healthCard.vaccines.add(
                Vaccine(
                    healthCard = healthCard,
                    name = it.name,
                    appliedDate = it.appliedDate?.let { d -> LocalDate.parse(d) },
                    nextDose = it.nextDose?.let { d -> LocalDate.parse(d) },
                    notes = it.notes,
                    proofUploaded = it.proofUploaded
                )
            )
        }
        healthCard.conditions.clear()
        request.conditions.forEach {
            healthCard.conditions.add(
                Condition(
                    healthCard = healthCard,
                    name = it.name,
                    inTreatment = it.inTreatment,
                    medication = it.medication,
                    startDate = it.startDate?.let { d -> LocalDate.parse(d) }
                )
            )
        }
        return healthCardRepository.save(healthCard).toResponse()
    }

    fun get(petId: UUID): HealthCardResponse {
        val card = healthCardRepository.findByPetId(petId) ?: throw NoSuchElementException("Carteira não encontrada")
        return card.toResponse()
    }

    private fun HealthCard.toResponse() = HealthCardResponse(
        id = id.toString(),
        petId = pet.id.toString(),
        birthDate = birthDate?.toString(),
        isEstimatedDate = isEstimatedDate,
        isCastrated = isCastrated,
        hasMicrochip = hasMicrochip,
        microchipCode = microchipCode,
        address = address,
        vaccines = vaccines.map {
            VaccineResponse(
                id = it.id.toString(),
                name = it.name,
                appliedDate = it.appliedDate?.toString(),
                nextDose = it.nextDose?.toString(),
                notes = it.notes,
                proofUploaded = it.proofUploaded
            )
        },
        conditions = conditions.map {
            ConditionResponse(
                id = it.id.toString(),
                name = it.name,
                inTreatment = it.inTreatment,
                medication = it.medication,
                startDate = it.startDate?.toString()
            )
        }
    )
}
