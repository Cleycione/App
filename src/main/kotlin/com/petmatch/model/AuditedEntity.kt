package com.petmatch.model

import jakarta.persistence.Column
import jakarta.persistence.EntityListeners
import jakarta.persistence.MappedSuperclass
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import java.time.OffsetDateTime

@MappedSuperclass
@EntityListeners(AuditingEntityListener::class)
abstract class AuditedEntity : BaseEntity() {
    @CreatedDate
    @Column(nullable = false, updatable = false)
    lateinit var createdAt: OffsetDateTime

    @LastModifiedDate
    @Column(nullable = false)
    lateinit var updatedAt: OffsetDateTime
}
