package com.petmatch.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.OffsetDateTime

@Entity
@Table(name = "vet_reviews")
class VetReview(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vet_clinic_id", nullable = false)
    var vetClinic: VetClinic,
    @Column(nullable = false)
    var userName: String,
    @Column(nullable = false)
    var rating: Double,
    var comment: String? = null,
    @Column(nullable = false)
    var date: OffsetDateTime
) : AuditedEntity()
