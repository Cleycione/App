package com.petmatch.repository

import com.petmatch.model.Product
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface ProductRepository : JpaRepository<Product, UUID> {
    fun findByPartnerId(partnerId: UUID): List<Product>
}
