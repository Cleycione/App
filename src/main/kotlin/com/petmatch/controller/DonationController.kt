package com.petmatch.controller

import com.petmatch.dto.DonationCreateRequest
import com.petmatch.dto.DonationResponse
import com.petmatch.dto.DonationUpdateRequest
import com.petmatch.dto.IdResponse
import com.petmatch.dto.OkResponse
import com.petmatch.dto.PageResponse
import com.petmatch.service.DonationService
import com.petmatch.util.SecurityUtils
import jakarta.validation.Valid
import org.springframework.data.domain.Pageable
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import com.petmatch.util.toPageResponse
import java.util.UUID

@RestController
@RequestMapping("/api/v1/donations")
class DonationController(private val donationService: DonationService) {
    @PostMapping
    fun create(@Valid @RequestBody request: DonationCreateRequest): IdResponse =
        IdResponse(donationService.create(SecurityUtils.currentUserId(), request).id)

    @PatchMapping("/{id}")
    fun update(@PathVariable id: UUID, @RequestBody request: DonationUpdateRequest): IdResponse =
        IdResponse(donationService.update(SecurityUtils.currentUserId(), id, request).id)

    @GetMapping("/{id}")
    fun get(@PathVariable id: UUID): DonationResponse = donationService.get(id)

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: UUID): OkResponse {
        donationService.delete(SecurityUtils.currentUserId(), id)
        return OkResponse()
    }

    @GetMapping
    fun search(
        @RequestParam(required = false) species: String?,
        @RequestParam(required = false) size: String?,
        @RequestParam(required = false) ageRange: String?,
        @RequestParam(required = false) query: String?,
        @RequestParam(required = false) status: String?,
        @RequestParam(required = false) lat: Double?,
        @RequestParam(required = false) lng: Double?,
        @RequestParam(required = false) radiusKm: Double?,
        pageable: Pageable
    ): PageResponse<DonationResponse> =
        donationService.search(species, size, ageRange, query, status, lat, lng, radiusKm, pageable)
            .toPageResponse()
}
