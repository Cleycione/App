package com.petmatch.repository

import com.petmatch.model.Wallet
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface WalletRepository : JpaRepository<Wallet, UUID> {
    fun findByUserId(userId: UUID): Wallet?
}
