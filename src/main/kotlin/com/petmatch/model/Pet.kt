package com.petmatch.model

import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToOne
import jakarta.persistence.Table
import java.time.LocalDate

@Entity
@Table(name = "pets")
class Pet(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    var user: User,
    @Column(nullable = false)
    var name: String,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var species: Species,
    var breed: String? = null,
    var color: String? = null,
    @Enumerated(EnumType.STRING)
    var size: PetSize? = null,
    @Enumerated(EnumType.STRING)
    var sex: Sex? = null,
    var age: Int? = null,
    var photoUrl: String? = null,
    @Column(nullable = false)
    var isLost: Boolean = false,
    var lostDate: LocalDate? = null,
    var lastSeenLocation: String? = null
) : AuditedEntity() {

    @OneToOne(mappedBy = "pet", cascade = [CascadeType.ALL], fetch = FetchType.LAZY, orphanRemoval = true)
    var healthCard: HealthCard? = null
}
