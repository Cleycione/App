package com.petmatch.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "vet_applications")
class VetApplication(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    var user: User,
    @Column(nullable = false)
    var name: String,
    var photoUrl: String? = null,
    var specialties: String? = null,
    var description: String? = null,
    var phone: String? = null,
    @Column(nullable = false)
    var showPhone: Boolean = true,
    var hours: String? = null,
    @Column(nullable = false)
    var acceptsEmergency: Boolean = false,
    var neighborhood: String? = null,
    @Column(nullable = false)
    var crmv: String,
    var location: String? = null,
    var documentUrl: String? = null,
    @Column(nullable = false)
    var privacyConsent: Boolean = false,
    @Column(nullable = false)
    var status: String = "PENDING"
) : AuditedEntity()

