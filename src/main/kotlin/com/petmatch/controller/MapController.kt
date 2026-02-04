package com.petmatch.controller

import com.petmatch.dto.PostResponse
import com.petmatch.dto.PageResponse
import com.petmatch.service.PostService
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import com.petmatch.util.toPageResponse

@RestController
@RequestMapping("/api/v1/map")
class MapController(private val postService: PostService) {
    @GetMapping("/posts")
    fun mapPosts(
        @RequestParam(required = false) status: String?,
        @RequestParam(required = false) radiusKm: Double?,
        @RequestParam(required = false) lat: Double?,
        @RequestParam(required = false) lng: Double?,
        pageable: Pageable
    ): PageResponse<PostResponse> =
        run {
            val sanitized = if (pageable.sort.any { it.property == "[]" }) {
                PageRequest.of(pageable.pageNumber, pageable.pageSize)
            } else {
                pageable
            }
            postService.search(status, radiusKm, null, null, null, null, null, lat, lng, sanitized)
                .toPageResponse()
        }
}
