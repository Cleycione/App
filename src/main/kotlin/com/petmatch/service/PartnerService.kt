package com.petmatch.service

import com.petmatch.dto.ApplicationStatusResponse
import com.petmatch.dto.PartnerCreateRequest
import com.petmatch.dto.PartnerProductCreateRequest
import com.petmatch.dto.PartnerProductUpdateRequest
import com.petmatch.dto.PartnerResponse
import com.petmatch.dto.ProductResponse
import com.petmatch.dto.ReviewCreateRequest
import com.petmatch.dto.ReviewResponse
import com.petmatch.model.Partner
import com.petmatch.model.PartnerReview
import com.petmatch.model.Product
import com.petmatch.repository.PartnerRepository
import com.petmatch.repository.PartnerReviewRepository
import com.petmatch.repository.ProductRepository
import com.petmatch.repository.UserRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.math.BigDecimal
import java.time.OffsetDateTime
import java.util.UUID

@Service
class PartnerService(
    private val partnerRepository: PartnerRepository,
    private val productRepository: ProductRepository,
    private val partnerReviewRepository: PartnerReviewRepository,
    private val userRepository: UserRepository
) {
    fun search(lat: Double?, lng: Double?, radiusKm: Double?, pageable: Pageable): Page<PartnerResponse> {
        val radiusMeters = radiusKm?.times(1000)
        return partnerRepository.search(lat, lng, radiusMeters, pageable).map {
            PartnerResponse(
                id = it.getId().toString(),
                name = it.getName(),
                category = it.getCategory(),
                logoUrl = it.getLogoUrl(),
                rating = it.getRating(),
                reviewCount = it.getReviewCount(),
                neighborhood = it.getLocationNeighborhood(),
                city = it.getLocationCity(),
                state = it.getLocationState(),
                latitude = it.getLocationLatitude(),
                longitude = it.getLocationLongitude(),
                distanceKm = it.getDistanceKm(),
                description = it.getDescription(),
                phone = it.getPhone(),
                showPhone = it.getShowPhone(),
                hours = it.getHours(),
                delivery = it.getDelivery(),
                products = emptyList(),
                reviews = emptyList()
            )
        }
    }

    fun get(id: UUID): PartnerResponse {
        val partner = partnerRepository.findById(id).orElseThrow { NoSuchElementException("Parceiro não encontrado") }
        return partner.toResponse()
    }

    fun create(userId: UUID, request: PartnerCreateRequest): ApplicationStatusResponse {
        userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        val partner = Partner(
            name = request.name,
            category = request.category,
            logoUrl = request.logoUrl,
            description = request.description,
            phone = request.phone,
            showPhone = request.showPhone,
            email = request.email,
            hours = request.hours,
            delivery = request.delivery,
            cnpj = request.cnpj,
            locationText = request.location,
            privacyConsent = request.privacyConsent,
            status = "ACTIVE"
        ).apply {
            location.neighborhood = request.neighborhood
        }
        val saved = partnerRepository.save(partner)
        return ApplicationStatusResponse(saved.id.toString(), saved.status)
    }

    fun addProduct(userId: UUID, partnerId: UUID, request: PartnerProductCreateRequest): String {
        userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        val partner = partnerRepository.findById(partnerId).orElseThrow { NoSuchElementException("Parceiro não encontrado") }
        val product = Product(
            partner = partner,
            name = request.name,
            category = request.category,
            price = request.price.toBigDecimalOrNull() ?: BigDecimal.ZERO,
            availability = true,
            availabilityText = request.availability,
            imageUrl = request.imageUrl
        )
        return productRepository.save(product).id.toString()
    }

    fun updateProduct(
        userId: UUID,
        partnerId: UUID,
        productId: UUID,
        request: PartnerProductUpdateRequest
    ): String {
        userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        val product = productRepository.findById(productId).orElseThrow { NoSuchElementException("Produto não encontrado") }
        if (product.partner.id != partnerId) throw IllegalArgumentException("Produto não pertence ao parceiro")
        request.price?.let { product.price = it.toBigDecimalOrNull() ?: product.price }
        request.availability?.let { product.availabilityText = it }
        return productRepository.save(product).id.toString()
    }

    fun deleteProduct(userId: UUID, partnerId: UUID, productId: UUID) {
        userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        val product = productRepository.findById(productId).orElseThrow { NoSuchElementException("Produto não encontrado") }
        if (product.partner.id != partnerId) throw IllegalArgumentException("Produto não pertence ao parceiro")
        productRepository.delete(product)
    }

    fun addReview(userId: UUID, partnerId: UUID, request: ReviewCreateRequest): String {
        val user = userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        val partner = partnerRepository.findById(partnerId).orElseThrow { NoSuchElementException("Parceiro não encontrado") }
        val review = partnerReviewRepository.save(
            PartnerReview(
                partner = partner,
                userName = user.name,
                rating = request.rating.toDouble(),
                comment = request.comment,
                date = OffsetDateTime.now()
            )
        )
        val newCount = partner.reviewCount + 1
        partner.rating = ((partner.rating * partner.reviewCount) + review.rating) / newCount
        partner.reviewCount = newCount
        partnerRepository.save(partner)
        return review.id.toString()
    }

    private fun Partner.toResponse() = PartnerResponse(
        id = id.toString(),
        name = name,
        category = category,
        logoUrl = logoUrl,
        rating = rating,
        reviewCount = reviewCount,
        neighborhood = location.neighborhood,
        city = location.city,
        state = location.state,
        latitude = location.latitude,
        longitude = location.longitude,
        distanceKm = null,
        description = description,
        phone = phone,
        showPhone = showPhone,
        hours = hours,
        delivery = delivery,
        products = products.map {
            ProductResponse(
                id = it.id.toString(),
                name = it.name,
                category = it.category,
                price = it.price,
                availability = it.availabilityText ?: if (it.availability) "Em estoque" else "Indisponível",
                imageUrl = it.imageUrl
            )
        },
        reviews = reviews.map {
            ReviewResponse(
                userName = it.userName,
                rating = it.rating,
                comment = it.comment,
                date = it.date.toString()
            )
        }
    )
}
