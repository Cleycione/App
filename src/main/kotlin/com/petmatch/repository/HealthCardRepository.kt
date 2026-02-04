package com.petmatch.repository

import com.petmatch.model.HealthCard
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface HealthCardRepository : JpaRepository<HealthCard, UUID> {
    fun findByPetId(petId: UUID): HealthCard?
}
