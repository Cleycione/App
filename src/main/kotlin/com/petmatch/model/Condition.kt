package com.petmatch.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.LocalDate

@Entity
@Table(name = "conditions")
class Condition(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "health_card_id", nullable = false)
    var healthCard: HealthCard,
    @Column(nullable = false)
    var name: String,
    @Column(nullable = false)
    var inTreatment: Boolean = false,
    var medication: String? = null,
    var startDate: LocalDate? = null
) : AuditedEntity()
