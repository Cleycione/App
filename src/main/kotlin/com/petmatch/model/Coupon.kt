package com.petmatch.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.LocalDate

@Entity
@Table(name = "coupons")
class Coupon(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wallet_id", nullable = false)
    var wallet: Wallet,
    @Column(nullable = false, unique = true)
    var code: String,
    @Column(nullable = false)
    var partnerName: String,
    @Column(nullable = false)
    var discount: String,
    @Column(nullable = false)
    var validUntil: LocalDate,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: CouponStatus = CouponStatus.ACTIVE
) : AuditedEntity()
