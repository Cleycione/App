package com.petmatch.repository

import com.petmatch.model.VetClinic
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.util.UUID

interface VetClinicRepository : JpaRepository<VetClinic, UUID> {
    @Query(
        value = """
            SELECT v.*,
                   CASE 
                     WHEN :lat IS NULL OR :lng IS NULL THEN NULL
                     ELSE ST_DistanceSphere(v.point::geometry, ST_MakePoint(:lng, :lat)) / 1000
                   END AS distance_km
            FROM vet_clinics v
            WHERE (
                  :radiusMeters IS NULL OR :lat IS NULL OR :lng IS NULL
                  OR ST_DWithin(
                      v.point,
                      ST_SetSRID(ST_MakePoint(:lng, :lat), 4326)::geography,
                      :radiusMeters
                  )
            )
            """,
        countQuery = """
            SELECT COUNT(*)
            FROM vet_clinics v
            WHERE (
                  :radiusMeters IS NULL OR :lat IS NULL OR :lng IS NULL
                  OR ST_DWithin(
                      v.point,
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
    ): Page<VetClinicWithDistanceProjection>
}

interface VetClinicWithDistanceProjection {
    fun getId(): UUID
    fun getName(): String
    fun getType(): String
    fun getPhotoUrl(): String?
    fun getRating(): Double
    fun getReviewCount(): Int
    fun getEmergency24h(): Boolean
    fun getAcceptsEmergency(): Boolean
    fun getDescription(): String?
    fun getPhone(): String?
    fun getShowPhone(): Boolean
    fun getHours(): String?
    fun getLocationNeighborhood(): String?
    fun getLocationCity(): String?
    fun getLocationState(): String?
    fun getLocationLatitude(): Double?
    fun getLocationLongitude(): Double?
    fun getDistanceKm(): Double?
}
