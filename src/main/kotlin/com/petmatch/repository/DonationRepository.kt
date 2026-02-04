package com.petmatch.repository

import com.petmatch.model.Donation
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.util.UUID

interface DonationRepository : JpaRepository<Donation, UUID> {
    @Query(
        value = """
            SELECT d.*, 
                   CASE 
                     WHEN :lat IS NULL OR :lng IS NULL THEN NULL
                     ELSE ST_DistanceSphere(d.point::geometry, ST_MakePoint(:lng, :lat)) / 1000
                   END AS distance_km
            FROM donations d
            WHERE (:species IS NULL OR d.species = :species)
              AND (:size IS NULL OR d.size = :size)
              AND (:ageRange IS NULL OR d.age_range = :ageRange)
              AND (:status IS NULL OR d.status = :status)
              AND (
                :query IS NULL OR
                LOWER(d.pet_name) LIKE LOWER(CONCAT('%', :query, '%')) OR
                LOWER(d.observations) LIKE LOWER(CONCAT('%', :query, '%')) OR
                LOWER(d.temperament) LIKE LOWER(CONCAT('%', :query, '%'))
              )
              AND (
                  :radiusMeters IS NULL OR :lat IS NULL OR :lng IS NULL
                  OR ST_DWithin(
                      d.point,
                      ST_SetSRID(ST_MakePoint(:lng, :lat), 4326)::geography,
                      :radiusMeters
                  )
              )
            """,
        countQuery = """
            SELECT COUNT(*)
            FROM donations d
            WHERE (:species IS NULL OR d.species = :species)
              AND (:size IS NULL OR d.size = :size)
              AND (:ageRange IS NULL OR d.age_range = :ageRange)
              AND (:status IS NULL OR d.status = :status)
              AND (
                :query IS NULL OR
                LOWER(d.pet_name) LIKE LOWER(CONCAT('%', :query, '%')) OR
                LOWER(d.observations) LIKE LOWER(CONCAT('%', :query, '%')) OR
                LOWER(d.temperament) LIKE LOWER(CONCAT('%', :query, '%'))
              )
              AND (
                  :radiusMeters IS NULL OR :lat IS NULL OR :lng IS NULL
                  OR ST_DWithin(
                      d.point,
                      ST_SetSRID(ST_MakePoint(:lng, :lat), 4326)::geography,
                      :radiusMeters
                  )
              )
            """,
        nativeQuery = true
    )
    fun search(
        @Param("species") species: String?,
        @Param("size") size: String?,
        @Param("ageRange") ageRange: String?,
        @Param("query") query: String?,
        @Param("status") status: String?,
        @Param("lat") lat: Double?,
        @Param("lng") lng: Double?,
        @Param("radiusMeters") radiusMeters: Double?,
        pageable: Pageable
    ): Page<DonationWithDistanceProjection>
}

interface DonationWithDistanceProjection {
    fun getId(): UUID
    fun getPetName(): String
    fun getSpecies(): String
    fun getSize(): String
    fun getAgeRange(): String
    fun getDewormed(): Boolean
    fun getNeutered(): Boolean
    fun getVaccinated(): Boolean
    fun getHasPreexistingCondition(): Boolean
    fun getConditionDetails(): String?
    fun getObservations(): String?
    fun getTemperament(): String?
    fun getGoodWithKids(): Boolean
    fun getGoodWithPets(): Boolean
    fun getDonorName(): String
    fun getDonorPhone(): String?
    fun getDonorEmail(): String?
    fun getShowPhone(): Boolean
    fun getMemberSince(): java.time.Instant
    fun getStatus(): String
    fun getPublishedDate(): java.time.Instant
    fun getLocationNeighborhood(): String?
    fun getLocationCity(): String?
    fun getLocationState(): String?
    fun getLocationLatitude(): Double?
    fun getLocationLongitude(): Double?
    fun getDistanceKm(): Double?
}
