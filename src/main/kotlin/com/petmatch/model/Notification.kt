package com.petmatch.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.OffsetDateTime

@Entity
@Table(name = "notifications")
class Notification(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    var user: User,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var type: NotificationType,
    @Column(nullable = false)
    var title: String,
    @Column(nullable = false, length = 2000)
    var message: String,
    @Column(nullable = false)
    var time: OffsetDateTime,
    @Column(nullable = false)
    var read: Boolean = false,
    var imageUrl: String? = null,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var priority: NotificationPriority = NotificationPriority.NORMAL
) : AuditedEntity()
