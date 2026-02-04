package com.petmatch.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.OffsetDateTime
import java.util.UUID

@Entity
@Table(name = "wallet_transactions")
class WalletTransaction(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wallet_id", nullable = false)
    var wallet: Wallet,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var type: WalletTransactionType,
    @Column(nullable = false)
    var description: String,
    @Column(nullable = false)
    var amount: Int,
    @Column(nullable = false)
    var date: OffsetDateTime,
    var caseId: UUID? = null,
    var partnerName: String? = null
) : AuditedEntity()
