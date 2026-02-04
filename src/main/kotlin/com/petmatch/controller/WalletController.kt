package com.petmatch.controller

import com.petmatch.dto.CouponGenerateRequest
import com.petmatch.dto.CouponResponse
import com.petmatch.dto.OkResponse
import com.petmatch.dto.PageResponse
import com.petmatch.dto.WalletResponse
import com.petmatch.dto.WalletTransactionResponse
import com.petmatch.model.WalletTransactionType
import com.petmatch.service.WalletService
import com.petmatch.util.SecurityUtils
import org.springframework.data.domain.Pageable
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import com.petmatch.util.toPageResponse

@RestController
@RequestMapping("/api/v1/wallet")
class WalletController(private val walletService: WalletService) {
    @GetMapping
    fun get(): WalletResponse = walletService.getWallet(SecurityUtils.currentUserId())

    @GetMapping("/transactions")
    fun listTransactions(pageable: Pageable): PageResponse<WalletTransactionResponse> =
        walletService.listTransactions(SecurityUtils.currentUserId(), pageable).toPageResponse()

    @PostMapping("/transactions")
    fun addTransaction(
        @RequestParam type: WalletTransactionType,
        @RequestParam description: String,
        @RequestParam amount: Int
    ): OkResponse {
        walletService.addTransaction(SecurityUtils.currentUserId(), type, description, amount)
        return OkResponse()
    }

    @PostMapping("/coupons")
    fun generateCoupon(@RequestBody request: CouponGenerateRequest): CouponResponse =
        walletService.generateCoupon(SecurityUtils.currentUserId(), request)
}
