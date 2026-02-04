package com.petmatch.service

import com.petmatch.dto.NotificationCountResponse
import com.petmatch.dto.NotificationResponse
import com.petmatch.repository.NotificationRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class NotificationService(
    private val notificationRepository: NotificationRepository
) {
    fun list(userId: UUID, pageable: Pageable): Page<NotificationResponse> =
        notificationRepository.findByUserIdOrderByTimeDesc(userId, pageable).map {
            NotificationResponse(
                id = it.id.toString(),
                type = it.type.name,
                title = it.title,
                message = it.message,
                time = it.time.toString(),
                read = it.read,
                imageUrl = it.imageUrl,
                priority = it.priority.name
            )
        }

    fun markRead(userId: UUID, notificationId: UUID) {
        val notification = notificationRepository.findById(notificationId)
            .orElseThrow { NoSuchElementException("Notificação não encontrada") }
        if (notification.user.id != userId) throw IllegalArgumentException("Sem permissão")
        notification.read = true
        notificationRepository.save(notification)
    }

    fun countUnread(userId: UUID): NotificationCountResponse =
        NotificationCountResponse(notificationRepository.countByUserIdAndReadFalse(userId))

    fun markAllRead(userId: UUID) {
        val notifications = notificationRepository.findByUserIdOrderByTimeDesc(userId)
        if (notifications.isEmpty()) return
        notifications.forEach { it.read = true }
        notificationRepository.saveAll(notifications)
    }
}
