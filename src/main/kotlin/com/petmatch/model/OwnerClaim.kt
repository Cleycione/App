package com.petmatch.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "owner_claims")
class OwnerClaim(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "post_id", nullable = false)
    var post: Post,
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    var user: User,
    @Column(nullable = false)
    var animalName: String,
    @Column(nullable = false, length = 2000)
    var specificCharacteristics: String,
    @Column(nullable = false, length = 1000)
    var lastSeenInfo: String,
    var proofPhotoUrl: String? = null,
    var additionalInfo: String? = null,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: ClaimStatus = ClaimStatus.PENDENTE
) : AuditedEntity()
