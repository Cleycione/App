package com.petmatch.repository

import com.petmatch.model.Pet
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface PetRepository : JpaRepository<Pet, UUID> {
    fun findByUserId(userId: UUID): List<Pet>
    fun findByUserId(userId: UUID, pageable: Pageable): Page<Pet>
}
