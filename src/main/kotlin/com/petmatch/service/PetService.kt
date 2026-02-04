package com.petmatch.service

import com.petmatch.dto.PetCreateRequest
import com.petmatch.dto.PetResponse
import com.petmatch.dto.PetUpdateRequest
import com.petmatch.model.Pet
import com.petmatch.model.PetSize
import com.petmatch.model.Sex
import com.petmatch.model.Species
import com.petmatch.repository.PetRepository
import com.petmatch.repository.UserRepository
import com.petmatch.util.enumValueOrNull
import com.petmatch.util.enumValueOrThrow
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.time.LocalDate
import java.util.UUID

@Service
class PetService(
    private val petRepository: PetRepository,
    private val userRepository: UserRepository
) {
    fun create(userId: UUID, request: PetCreateRequest): PetResponse {
        val user = userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        val pet = Pet(
            user = user,
            name = request.name,
            species = enumValueOrThrow<Species>(request.species, "species"),
            breed = request.breed,
            color = request.color,
            size = enumValueOrNull<PetSize>(request.size),
            sex = enumValueOrNull<Sex>(request.sex),
            age = request.age,
            photoUrl = request.photoUrl,
            isLost = request.isLost,
            lostDate = request.lostDate?.let { LocalDate.parse(it) },
            lastSeenLocation = request.lastSeenLocation
        )
        return petRepository.save(pet).toResponse()
    }

    fun update(userId: UUID, petId: UUID, request: PetUpdateRequest): PetResponse {
        val pet = petRepository.findById(petId).orElseThrow { NoSuchElementException("Pet não encontrado") }
        if (pet.user.id != userId) throw IllegalArgumentException("Sem permissão para editar o pet")
        request.name?.let { pet.name = it }
        request.species?.let { pet.species = enumValueOrThrow<Species>(it, "species") }
        request.breed?.let { pet.breed = it }
        request.color?.let { pet.color = it }
        request.size?.let { pet.size = enumValueOrNull<PetSize>(it) }
        request.sex?.let { pet.sex = enumValueOrNull<Sex>(it) }
        request.age?.let { pet.age = it }
        request.photoUrl?.let { pet.photoUrl = it }
        request.isLost?.let { pet.isLost = it }
        request.lostDate?.let { pet.lostDate = LocalDate.parse(it) }
        request.lastSeenLocation?.let { pet.lastSeenLocation = it }
        return petRepository.save(pet).toResponse()
    }

    fun listByUser(userId: UUID, pageable: Pageable): Page<PetResponse> =
        petRepository.findByUserId(userId, pageable).map { it.toResponse() }

    fun get(petId: UUID): PetResponse =
        petRepository.findById(petId).orElseThrow { NoSuchElementException("Pet não encontrado") }.toResponse()

    fun delete(userId: UUID, petId: UUID) {
        val pet = petRepository.findById(petId).orElseThrow { NoSuchElementException("Pet não encontrado") }
        if (pet.user.id != userId) throw IllegalArgumentException("Sem permissão para apagar o pet")
        petRepository.delete(pet)
    }

    private fun Pet.toResponse() = PetResponse(
        id = id.toString(),
        name = name,
        species = species.name,
        breed = breed,
        color = color,
        size = size?.name,
        sex = sex?.name,
        age = age,
        photoUrl = photoUrl,
        isLost = isLost,
        lostDate = lostDate?.toString(),
        lastSeenLocation = lastSeenLocation
    )
}
