package com.petmatch.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "vet_photos")
class VetPhoto(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vet_clinic_id", nullable = false)
    var vetClinic: VetClinic,
    @Column(nullable = false)
    var url: String
) : AuditedEntity()
