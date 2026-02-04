package com.petmatch.service

import com.petmatch.dto.ApplicationStatusResponse
import com.petmatch.dto.ReviewCreateRequest
import com.petmatch.dto.ReviewResponse
import com.petmatch.dto.VetApplicationRequest
import com.petmatch.dto.VetClinicResponse
import com.petmatch.model.VetApplication
import com.petmatch.model.VetReview
import com.petmatch.model.VetClinic
import com.petmatch.repository.UserRepository
import com.petmatch.repository.VetApplicationRepository
import com.petmatch.repository.VetClinicRepository
import com.petmatch.repository.VetReviewRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.time.OffsetDateTime
import java.util.UUID

@Service
class VetClinicService(
    private val vetClinicRepository: VetClinicRepository,
    private val vetApplicationRepository: VetApplicationRepository,
    private val vetReviewRepository: VetReviewRepository,
    private val userRepository: UserRepository
) {
    fun search(lat: Double?, lng: Double?, radiusKm: Double?, pageable: Pageable): Page<VetClinicResponse> {
        val radiusMeters = radiusKm?.times(1000)
        return vetClinicRepository.search(lat, lng, radiusMeters, pageable).map {
            VetClinicResponse(
                id = it.getId().toString(),
                name = it.getName(),
                type = it.getType(),
                photoUrl = it.getPhotoUrl(),
                rating = it.getRating(),
                reviewCount = it.getReviewCount(),
                neighborhood = it.getLocationNeighborhood(),
                city = it.getLocationCity(),
                state = it.getLocationState(),
                latitude = it.getLocationLatitude(),
                longitude = it.getLocationLongitude(),
                distanceKm = it.getDistanceKm(),
                specialties = emptyList(),
                emergency24h = it.getEmergency24h(),
                acceptsEmergency = it.getAcceptsEmergency(),
                description = it.getDescription(),
                phone = it.getPhone(),
                showPhone = it.getShowPhone(),
                hours = it.getHours(),
                photos = emptyList(),
                reviews = emptyList()
            )
        }
    }

    fun get(id: UUID): VetClinicResponse {
        val vet = vetClinicRepository.findById(id).orElseThrow { NoSuchElementException("Clínica não encontrada") }
        return vet.toResponse()
    }

    fun createApplication(userId: UUID, request: VetApplicationRequest): ApplicationStatusResponse {
        val user = userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        val saved = vetApplicationRepository.save(
            VetApplication(
                user = user,
                name = request.name,
                photoUrl = request.photoUrl,
                specialties = request.specialties.joinToString(","),
                description = request.description,
                phone = request.phone,
                showPhone = request.showPhone,
                hours = request.hours,
                acceptsEmergency = request.acceptsEmergency,
                neighborhood = request.neighborhood,
                crmv = request.crmv,
                location = request.location,
                documentUrl = request.documentUrl,
                privacyConsent = request.privacyConsent,
                status = "PENDING"
            )
        )
        return ApplicationStatusResponse(saved.id.toString(), saved.status)
    }

    fun addReview(userId: UUID, vetId: UUID, request: ReviewCreateRequest): String {
        val user = userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        val vet = vetClinicRepository.findById(vetId).orElseThrow { NoSuchElementException("Clínica não encontrada") }
        val review = vetReviewRepository.save(
            VetReview(
                vetClinic = vet,
                userName = user.name,
                rating = request.rating.toDouble(),
                comment = request.comment,
                date = OffsetDateTime.now()
            )
        )
        val newCount = vet.reviewCount + 1
        vet.rating = ((vet.rating * vet.reviewCount) + review.rating) / newCount
        vet.reviewCount = newCount
        vetClinicRepository.save(vet)
        return review.id.toString()
    }

    private fun VetClinic.toResponse() = VetClinicResponse(
        id = id.toString(),
        name = name,
        type = type,
        photoUrl = photoUrl,
        rating = rating,
        reviewCount = reviewCount,
        neighborhood = location.neighborhood,
        city = location.city,
        state = location.state,
        latitude = location.latitude,
        longitude = location.longitude,
        distanceKm = null,
        specialties = specialties.toList(),
        emergency24h = emergency24h,
        acceptsEmergency = acceptsEmergency,
        description = description,
        phone = phone,
        showPhone = showPhone,
        hours = hours,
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
