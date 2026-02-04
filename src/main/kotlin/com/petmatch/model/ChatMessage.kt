package com.petmatch.model

import jakarta.persistence.Column
import jakarta.persistence.CollectionTable
import jakarta.persistence.ElementCollection
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.OffsetDateTime

@Entity
@Table(name = "chat_messages")
class ChatMessage(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    var user: User,
    @Column(nullable = false)
    var userName: String,
    var userAvatar: String? = null,
    @Column(nullable = false, length = 4000)
    var message: String,
    @Column(nullable = false)
    var timestamp: OffsetDateTime,
    @ElementCollection
    @CollectionTable(
        name = "chat_messages_mentions",
        joinColumns = [JoinColumn(name = "chat_message_id")]
    )
    @Column(name = "mentions")
    var mentions: MutableSet<String> = mutableSetOf(),
    var imageUrl: String? = null,
    @Column(nullable = false)
    var isPinned: Boolean = false
) : AuditedEntity()
