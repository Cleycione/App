package com.petmatch.service

import com.petmatch.dto.ApplicationStatusResponse
import com.petmatch.dto.CaregiverApplicationRequest
import com.petmatch.dto.CaregiverResponse
import com.petmatch.dto.ReviewCreateRequest
import com.petmatch.dto.ReviewResponse
import com.petmatch.model.CaregiverApplication
import com.petmatch.model.CaregiverReview
import com.petmatch.model.Caregiver
import com.petmatch.repository.CaregiverApplicationRepository
import com.petmatch.repository.CaregiverRepository
import com.petmatch.repository.CaregiverReviewRepository
import com.petmatch.repository.UserRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.time.OffsetDateTime
import java.util.UUID

@Service
class CaregiverService(
    private val caregiverRepository: CaregiverRepository,
    private val caregiverApplicationRepository: CaregiverApplicationRepository,
    private val caregiverReviewRepository: CaregiverReviewRepository,
    private val userRepository: UserRepository
) {
    fun search(lat: Double?, lng: Double?, radiusKm: Double?, pageable: Pageable): Page<CaregiverResponse> {
        val radiusMeters = radiusKm?.times(1000)
        return caregiverRepository.search(lat, lng, radiusMeters, pageable).map {
            CaregiverResponse(
                id = it.getId().toString(),
                name = it.getName(),
                photoUrl = it.getPhotoUrl(),
                rating = it.getRating(),
                reviewCount = it.getReviewCount(),
                neighborhood = it.getLocationNeighborhood(),
                city = it.getLocationCity(),
                state = it.getLocationState(),
                latitude = it.getLocationLatitude(),
                longitude = it.getLocationLongitude(),
                distanceKm = it.getDistanceKm(),
                verified = it.getVerified(),
                acceptsEmergency = it.getAcceptsEmergency(),
                available = it.getAvailable(),
                experience = it.getExperience(),
                petsAccepted = emptyList(),
                sizeAccepted = emptyList(),
                availability = it.getAvailability(),
                rules = it.getRules(),
                photos = emptyList(),
                reviews = emptyList()
            )
        }
    }

    fun get(id: UUID): CaregiverResponse {
        val caregiver = caregiverRepository.findById(id).orElseThrow { NoSuchElementException("Cuidador não encontrado") }
        return caregiver.toResponse()
    }

    fun createApplication(userId: UUID, request: CaregiverApplicationRequest): ApplicationStatusResponse {
        val user = userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        val saved = caregiverApplicationRepository.save(
            CaregiverApplication(
                user = user,
                name = request.name,
                phone = request.phone,
                email = request.email,
                address = request.address,
                experience = request.experience,
                petsAccepted = request.petsAccepted.joinToString(","),
                sizesAccepted = request.sizesAccepted.joinToString(","),
                availability = request.availability,
                emergency = request.emergency,
                observations = request.observations,
                photos = request.photos.joinToString(","),
                status = "PENDING"
            )
        )
        return ApplicationStatusResponse(saved.id.toString(), saved.status)
    }

    fun addReview(userId: UUID, caregiverId: UUID, request: ReviewCreateRequest): String {
        val user = userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        val caregiver = caregiverRepository.findById(caregiverId)
            .orElseThrow { NoSuchElementException("Cuidador não encontrado") }
        val review = caregiverReviewRepository.save(
            CaregiverReview(
                caregiver = caregiver,
                userName = user.name,
                rating = request.rating.toDouble(),
                comment = request.comment,
                date = OffsetDateTime.now()
            )
        )
        val newCount = caregiver.reviewCount + 1
        caregiver.rating = ((caregiver.rating * caregiver.reviewCount) + review.rating) / newCount
        caregiver.reviewCount = newCount
        caregiverRepository.save(caregiver)
        return review.id.toString()
    }

    private fun Caregiver.toResponse() = CaregiverResponse(
        id = id.toString(),
        name = name,
        photoUrl = photoUrl,
        rating = rating,
        reviewCount = reviewCount,
        neighborhood = location.neighborhood,
        city = location.city,
        state = location.state,
        latitude = location.latitude,
        longitude = location.longitude,
        distanceKm = null,
        verified = verified,
        acceptsEmergency = acceptsEmergency,
        available = available,
        experience = experience,
        petsAccepted = petsAccepted.map { it.name },
        sizeAccepted = sizeAccepted.map { it.name },
        availability = availability,
        rules = rules,
        photos = photos.map { it.url },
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
