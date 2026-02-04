package com.petmatch.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.LocalDate

@Entity
@Table(name = "vaccines")
class Vaccine(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "health_card_id", nullable = false)
    var healthCard: HealthCard,
    @Column(nullable = false)
    var name: String,
    var appliedDate: LocalDate? = null,
    var nextDose: LocalDate? = null,
    var notes: String? = null,
    @Column(nullable = false)
    var proofUploaded: Boolean = false
) : AuditedEntity()
