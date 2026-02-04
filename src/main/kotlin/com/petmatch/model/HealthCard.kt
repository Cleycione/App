package com.petmatch.model

import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.OneToMany
import jakarta.persistence.OneToOne
import jakarta.persistence.Table
import java.time.LocalDate

@Entity
@Table(name = "health_cards")
class HealthCard(
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pet_id", nullable = false, unique = true)
    var pet: Pet,
    var birthDate: LocalDate? = null,
    @Column(nullable = false)
    var isEstimatedDate: Boolean = false,
    @Column(nullable = false)
    var isCastrated: Boolean = false,
    @Column(nullable = false)
    var hasMicrochip: Boolean = false,
    var microchipCode: String? = null,
    var address: String? = null
) : AuditedEntity() {

    @OneToMany(mappedBy = "healthCard", cascade = [CascadeType.ALL], orphanRemoval = true)
    var vaccines: MutableList<Vaccine> = mutableListOf()

    @OneToMany(mappedBy = "healthCard", cascade = [CascadeType.ALL], orphanRemoval = true)
    var conditions: MutableList<Condition> = mutableListOf()
}
