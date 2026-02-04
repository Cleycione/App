package com.petmatch.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "caregiver_applications")
class CaregiverApplication(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    var user: User,
    @Column(nullable = false)
    var name: String,
    @Column(nullable = false)
    var phone: String,
    @Column(nullable = false)
    var email: String,
    @Column(nullable = false)
    var address: String,
    @Column(nullable = false)
    var experience: String,
    @Column(nullable = false)
    var petsAccepted: String,
    @Column(nullable = false)
    var sizesAccepted: String,
    @Column(nullable = false)
    var availability: String,
    @Column(nullable = false)
    var emergency: Boolean,
    var observations: String? = null,
    var photos: String? = null,
    @Column(nullable = false)
    var status: String = "PENDING"
) : AuditedEntity()

