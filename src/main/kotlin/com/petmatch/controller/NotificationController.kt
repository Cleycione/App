package com.petmatch.controller

import com.petmatch.dto.NotificationCountResponse
import com.petmatch.dto.NotificationResponse
import com.petmatch.dto.OkResponse
import com.petmatch.dto.PageResponse
import com.petmatch.service.NotificationService
import com.petmatch.util.SecurityUtils
import org.springframework.data.domain.Pageable
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import com.petmatch.util.toPageResponse
import java.util.UUID

@RestController
@RequestMapping("/api/v1/notifications")
class NotificationController(private val service: NotificationService) {
    @GetMapping
    fun list(pageable: Pageable): PageResponse<NotificationResponse> =
        service.list(SecurityUtils.currentUserId(), pageable).toPageResponse()

    @GetMapping("/unread-count")
    fun countUnread(): NotificationCountResponse = service.countUnread(SecurityUtils.currentUserId())

    @PostMapping("/{id}/read")
    fun markRead(@PathVariable id: UUID): OkResponse {
        service.markRead(SecurityUtils.currentUserId(), id)
        return OkResponse()
    }

    @PostMapping("/read-all")
    fun markAllRead(): OkResponse {
        service.markAllRead(SecurityUtils.currentUserId())
        return OkResponse()
    }
}
