package com.petmatch.controller

import com.petmatch.dto.IdResponse
import com.petmatch.dto.OkResponse
import com.petmatch.dto.PageResponse
import com.petmatch.dto.PetCreateRequest
import com.petmatch.dto.PetResponse
import com.petmatch.dto.PetUpdateRequest
import com.petmatch.dto.HealthCardRequest
import com.petmatch.dto.HealthCardResponse
import com.petmatch.service.HealthCardService
import com.petmatch.service.PetService
import com.petmatch.util.SecurityUtils
import jakarta.validation.Valid
import org.springframework.data.domain.Pageable
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import com.petmatch.util.toPageResponse
import java.util.UUID

@RestController
@RequestMapping("/api/v1/pets")
class PetController(
    private val petService: PetService,
    private val healthCardService: HealthCardService
) {
    @PostMapping
    fun create(@Valid @RequestBody request: PetCreateRequest): IdResponse =
        IdResponse(petService.create(SecurityUtils.currentUserId(), request).id)

    @PatchMapping("/{id}")
    fun update(@PathVariable id: UUID, @RequestBody request: PetUpdateRequest): IdResponse =
        IdResponse(petService.update(SecurityUtils.currentUserId(), id, request).id)

    @GetMapping
    fun listMine(pageable: Pageable): PageResponse<PetResponse> =
        petService.listByUser(SecurityUtils.currentUserId(), pageable).toPageResponse()

    @GetMapping("/{id}")
    fun get(@PathVariable id: UUID): PetResponse = petService.get(id)

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: UUID): OkResponse {
        petService.delete(SecurityUtils.currentUserId(), id)
        return OkResponse()
    }

    @GetMapping("/{id}/health-card")
    fun getHealthCard(@PathVariable id: UUID): HealthCardResponse =
        healthCardService.get(id)

    @PutMapping("/{id}/health-card")
    fun upsertHealthCard(
        @PathVariable id: UUID,
        @Valid @RequestBody request: HealthCardRequest
    ): OkResponse {
        healthCardService.upsert(id, request)
        return OkResponse()
    }
}
