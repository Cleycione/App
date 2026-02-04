package com.petmatch.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "products")
class Product(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "partner_id", nullable = false)
    var partner: Partner,
    @Column(nullable = false)
    var name: String,
    @Column(nullable = false)
    var category: String,
    @Column(nullable = false, precision = 12, scale = 2)
    var price: BigDecimal,
    @Column(nullable = false)
    var availability: Boolean = true,
    var availabilityText: String? = null,
    var imageUrl: String? = null
) : AuditedEntity()
