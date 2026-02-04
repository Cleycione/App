package com.petmatch.controller

import com.petmatch.dto.ApplicationStatusResponse
import com.petmatch.dto.IdResponse
import com.petmatch.dto.OkResponse
import com.petmatch.dto.PageResponse
import com.petmatch.dto.PartnerCreateRequest
import com.petmatch.dto.PartnerProductCreateRequest
import com.petmatch.dto.PartnerProductUpdateRequest
import com.petmatch.dto.PartnerResponse
import com.petmatch.dto.ReviewCreateRequest
import com.petmatch.service.PartnerService
import com.petmatch.util.SecurityUtils
import jakarta.validation.Valid
import org.springframework.data.domain.Pageable
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import com.petmatch.util.toPageResponse
import java.util.UUID

@RestController
@RequestMapping("/api/v1/partners")
class PartnerController(private val service: PartnerService) {
    @GetMapping
    fun search(
        @RequestParam(required = false) lat: Double?,
        @RequestParam(required = false) lng: Double?,
        @RequestParam(required = false) radiusKm: Double?,
        pageable: Pageable
    ): PageResponse<PartnerResponse> = service.search(lat, lng, radiusKm, pageable).toPageResponse()

    @GetMapping("/{id}")
    fun get(@PathVariable id: UUID): PartnerResponse = service.get(id)

    @PostMapping
    fun create(@Valid @RequestBody request: PartnerCreateRequest): ApplicationStatusResponse =
        service.create(SecurityUtils.currentUserId(), request)

    @PostMapping("/{id}/products")
    fun addProduct(
        @PathVariable id: UUID,
        @Valid @RequestBody request: PartnerProductCreateRequest
    ): IdResponse =
        IdResponse(service.addProduct(SecurityUtils.currentUserId(), id, request))

    @PutMapping("/{id}/products/{productId}")
    fun updateProduct(
        @PathVariable id: UUID,
        @PathVariable productId: UUID,
        @RequestBody request: PartnerProductUpdateRequest
    ): IdResponse =
        IdResponse(service.updateProduct(SecurityUtils.currentUserId(), id, productId, request))

    @DeleteMapping("/{id}/products/{productId}")
    fun deleteProduct(@PathVariable id: UUID, @PathVariable productId: UUID): OkResponse {
        service.deleteProduct(SecurityUtils.currentUserId(), id, productId)
        return OkResponse()
    }

    @PostMapping("/{id}/reviews")
    fun review(@PathVariable id: UUID, @Valid @RequestBody request: ReviewCreateRequest): IdResponse =
        IdResponse(service.addReview(SecurityUtils.currentUserId(), id, request))
}
