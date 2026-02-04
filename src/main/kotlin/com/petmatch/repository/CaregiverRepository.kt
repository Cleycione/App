package com.petmatch.repository

import com.petmatch.model.Caregiver
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.util.UUID

interface CaregiverRepository : JpaRepository<Caregiver, UUID> {
    @Query(
        value = """
            SELECT c.*,
                   CASE 
                     WHEN :lat IS NULL OR :lng IS NULL THEN NULL
                     ELSE ST_DistanceSphere(c.point::geometry, ST_MakePoint(:lng, :lat)) / 1000
                   END AS distance_km
            FROM caregivers c
            WHERE (
                  :radiusMeters IS NULL OR :lat IS NULL OR :lng IS NULL
                  OR ST_DWithin(
                      c.point,
                      ST_SetSRID(ST_MakePoint(:lng, :lat), 4326)::geography,
                      :radiusMeters
                  )
            )
            """,
        countQuery = """
            SELECT COUNT(*)
            FROM caregivers c
            WHERE (
                  :radiusMeters IS NULL OR :lat IS NULL OR :lng IS NULL
                  OR ST_DWithin(
                      c.point,
                      ST_SetSRID(ST_MakePoint(:lng, :lat), 4326)::geography,
                      :radiusMeters
                  )
            )
            """,
        nativeQuery = true
    )
    fun search(
        @Param("lat") lat: Double?,
        @Param("lng") lng: Double?,
        @Param("radiusMeters") radiusMeters: Double?,
        pageable: Pageable
    ): Page<CaregiverWithDistanceProjection>
}

interface CaregiverWithDistanceProjection {
    fun getId(): UUID
    fun getName(): String
    fun getPhotoUrl(): String?
    fun getRating(): Double
    fun getReviewCount(): Int
    fun getVerified(): Boolean
    fun getAcceptsEmergency(): Boolean
    fun getAvailable(): Boolean
    fun getExperience(): String?
    fun getAvailability(): String?
    fun getRules(): String?
    fun getLocationNeighborhood(): String?
    fun getLocationCity(): String?
    fun getLocationState(): String?
    fun getLocationLatitude(): Double?
    fun getLocationLongitude(): Double?
    fun getDistanceKm(): Double?
}
