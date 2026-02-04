package com.petmatch.controller

import com.petmatch.dto.HealthCardRequest
import com.petmatch.dto.HealthCardResponse
import com.petmatch.service.HealthCardService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/api/v1/health-cards")
class HealthCardController(private val service: HealthCardService) {
    @PutMapping("/{petId}")
    fun upsert(@PathVariable petId: UUID, @Valid @RequestBody request: HealthCardRequest): HealthCardResponse =
        service.upsert(petId, request)

    @GetMapping("/{petId}")
    fun get(@PathVariable petId: UUID): HealthCardResponse = service.get(petId)
}
