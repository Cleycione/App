package com.petmatch.model

import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.OneToMany
import jakarta.persistence.OneToOne
import jakarta.persistence.Table

@Entity
@Table(name = "wallets")
class Wallet(
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    var user: User,
    @Column(nullable = false)
    var balance: Int = 0,
    @Column(nullable = false)
    var totalEarned: Int = 0,
    @Column(nullable = false)
    var totalRedeemed: Int = 0
) : AuditedEntity() {

    @OneToMany(mappedBy = "wallet", cascade = [CascadeType.ALL], orphanRemoval = true)
    var transactions: MutableList<WalletTransaction> = mutableListOf()

    @OneToMany(mappedBy = "wallet", cascade = [CascadeType.ALL], orphanRemoval = true)
    var coupons: MutableList<Coupon> = mutableListOf()
}
