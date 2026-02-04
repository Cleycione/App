package com.petmatch.controller

import com.petmatch.dto.ClaimStatusResponse
import com.petmatch.dto.IdResponse
import com.petmatch.dto.OkResponse
import com.petmatch.dto.OwnerClaimRequest
import com.petmatch.dto.OwnerClaimResponse
import com.petmatch.dto.PageResponse
import com.petmatch.dto.PostCreateRequest
import com.petmatch.dto.PostResponse
import com.petmatch.dto.PostUpdateRequest
import com.petmatch.dto.PostUpdateResponse
import com.petmatch.model.ClaimStatus
import com.petmatch.service.PostService
import com.petmatch.util.SecurityUtils
import jakarta.validation.Valid
import org.springframework.data.domain.Pageable
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import com.petmatch.util.toPageResponse
import jakarta.annotation.security.PermitAll
import org.springframework.data.domain.PageRequest
import java.util.UUID

@RestController
@RequestMapping("/api/v1/posts")
class PostController(private val postService: PostService) {

    @PostMapping
    fun create(@Valid @RequestBody request: PostCreateRequest): IdResponse =
        IdResponse(postService.create(SecurityUtils.currentUserId(), request).id)

    @PatchMapping("/{id}")
    fun update(@PathVariable id: UUID, @RequestBody request: PostUpdateRequest): IdResponse =
        IdResponse(postService.update(SecurityUtils.currentUserId(), id, request).id)

    @PermitAll
    @GetMapping("/{id}")
    fun get(@PathVariable id: UUID): PostResponse = postService.get(id)

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: UUID): OkResponse {
        postService.delete(SecurityUtils.currentUserId(), id)
        return OkResponse()
    }

    @PermitAll
    @GetMapping
    fun search(
        @RequestParam(required = false) status: String?,
        @RequestParam(required = false) radiusKm: Double?,
        @RequestParam(required = false) lat: Double?,
        @RequestParam(required = false) lng: Double?,
        @RequestParam(required = false) query: String?,
        pageable: Pageable
    ): PageResponse<PostResponse> =
        run {
            val sanitized = if (pageable.sort.any { it.property == "[]" }) {
                PageRequest.of(pageable.pageNumber, pageable.pageSize)
            } else {
                pageable
            }
            postService.search(status, radiusKm, query, null, null, null, null, lat, lng, sanitized).toPageResponse()
        }

    @PostMapping("/{id}/updates")
    fun addUpdate(@PathVariable id: UUID, @RequestParam message: String): OkResponse {
        postService.addUpdate(SecurityUtils.currentUserId(), id, message)
        return OkResponse()
    }

    @PermitAll
    @GetMapping("/{id}/timeline")
    fun timeline(@PathVariable id: UUID): List<PostUpdateResponse> =
        postService.timeline(id)

    @PostMapping("/{id}/claims")
    fun createClaim(@PathVariable id: UUID, @Valid @RequestBody request: OwnerClaimRequest): ClaimStatusResponse {
        val created = postService.createOwnerClaim(SecurityUtils.currentUserId(), id, request)
        val status = if (created.status == "PENDENTE") "PENDING" else created.status
        return ClaimStatusResponse(created.id, status)
    }

    @PermitAll
    @GetMapping("/{id}/claims")
    fun listClaims(@PathVariable id: UUID): List<OwnerClaimResponse> =
        postService.listClaims(id)

    @PatchMapping("/claims/{claimId}")
    fun updateClaimStatus(
        @PathVariable claimId: UUID,
        @RequestParam status: ClaimStatus
    ): OwnerClaimResponse =
        postService.updateClaimStatus(SecurityUtils.currentUserId(), claimId, status)
}
