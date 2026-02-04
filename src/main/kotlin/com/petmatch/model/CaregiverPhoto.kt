package com.petmatch.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "caregiver_photos")
class CaregiverPhoto(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "caregiver_id", nullable = false)
    var caregiver: Caregiver,
    @Column(nullable = false)
    var url: String
) : AuditedEntity()
