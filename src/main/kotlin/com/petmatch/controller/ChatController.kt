package com.petmatch.controller

import com.petmatch.dto.ChatMessageCreateRequest
import com.petmatch.dto.ChatMessageItemResponse
import com.petmatch.dto.ChatResponse
import com.petmatch.dto.IdResponse
import com.petmatch.dto.PageResponse
import com.petmatch.service.ChatService
import com.petmatch.util.SecurityUtils
import com.petmatch.util.toPageResponse
import jakarta.validation.Valid
import org.springframework.data.domain.Pageable
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/api/v1/chats")
class ChatController(private val chatService: ChatService) {
    @GetMapping
    fun listChats(pageable: Pageable): PageResponse<ChatResponse> =
        chatService.listChats(SecurityUtils.currentUserId(), pageable).toPageResponse()

    @GetMapping("/{id}/messages")
    fun listMessages(@PathVariable id: UUID, pageable: Pageable): PageResponse<ChatMessageItemResponse> =
        chatService.listMessages(SecurityUtils.currentUserId(), id, pageable).toPageResponse()

    @PostMapping("/{id}/messages")
    fun sendMessage(@PathVariable id: UUID, @Valid @RequestBody request: ChatMessageCreateRequest): IdResponse =
        IdResponse(chatService.sendMessage(SecurityUtils.currentUserId(), id, request))
}
