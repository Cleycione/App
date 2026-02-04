package com.petmatch.controller

import com.petmatch.dto.ApplicationStatusResponse
import com.petmatch.dto.IdResponse
import com.petmatch.dto.PageResponse
import com.petmatch.dto.ReviewCreateRequest
import com.petmatch.dto.VetApplicationRequest
import com.petmatch.dto.VetClinicResponse
import com.petmatch.service.VetClinicService
import com.petmatch.util.SecurityUtils
import jakarta.validation.Valid
import org.springframework.data.domain.Pageable
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import com.petmatch.util.toPageResponse
import java.util.UUID

@RestController
@RequestMapping("/api/v1/vets")
class VetClinicController(private val service: VetClinicService) {
    @GetMapping
    fun search(
        @RequestParam(required = false) lat: Double?,
        @RequestParam(required = false) lng: Double?,
        @RequestParam(required = false) radiusKm: Double?,
        pageable: Pageable
    ): PageResponse<VetClinicResponse> = service.search(lat, lng, radiusKm, pageable).toPageResponse()

    @GetMapping("/{id}")
    fun get(@PathVariable id: UUID): VetClinicResponse = service.get(id)

    @PostMapping("/applications")
    fun apply(@Valid @RequestBody request: VetApplicationRequest): ApplicationStatusResponse =
        service.createApplication(SecurityUtils.currentUserId(), request)

    @PostMapping("/{id}/reviews")
    fun review(@PathVariable id: UUID, @Valid @RequestBody request: ReviewCreateRequest): IdResponse =
        IdResponse(service.addReview(SecurityUtils.currentUserId(), id, request))
}
