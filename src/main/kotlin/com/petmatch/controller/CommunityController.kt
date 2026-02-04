package com.petmatch.controller

import com.petmatch.dto.ChatMessageRequest
import com.petmatch.dto.ChatMessageResponse
import com.petmatch.dto.IdResponse
import com.petmatch.dto.MentionResponse
import com.petmatch.dto.OkResponse
import com.petmatch.dto.PageResponse
import com.petmatch.service.CommunityService
import com.petmatch.util.SecurityUtils
import jakarta.validation.Valid
import org.springframework.data.domain.Pageable
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import com.petmatch.util.toPageResponse
import java.util.UUID

@RestController
@RequestMapping("/api/v1/community")
class CommunityController(private val service: CommunityService) {
    @GetMapping("/messages")
    fun listMessages(pageable: Pageable): PageResponse<ChatMessageResponse> =
        service.listMessages(pageable).toPageResponse()

    @PostMapping("/messages")
    fun postMessage(@Valid @RequestBody request: ChatMessageRequest): IdResponse =
        IdResponse(service.postMessage(SecurityUtils.currentUserId(), request).id)

    @GetMapping("/mentions")
    fun listMentions(pageable: Pageable): PageResponse<MentionResponse> =
        service.listMentions(SecurityUtils.currentUserId(), pageable).toPageResponse()

    @PostMapping("/mentions/{id}/read")
    fun markMentionRead(@PathVariable id: UUID): OkResponse {
        service.markMentionRead(id)
        return OkResponse()
    }

    @PostMapping("/mentions/read-all")
    fun markAllMentionsRead(): OkResponse {
        service.markAllMentionsRead(SecurityUtils.currentUserId())
        return OkResponse()
    }
}
