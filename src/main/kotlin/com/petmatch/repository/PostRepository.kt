package com.petmatch.repository

import com.petmatch.model.Post
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.util.UUID

interface PostRepository : JpaRepository<Post, UUID> {

    @Query(
        value = """
            SELECT p.*, 
                   CASE 
                     WHEN :lat IS NULL OR :lng IS NULL THEN NULL
                     ELSE ST_DistanceSphere(p.point::geometry, ST_MakePoint(:lng, :lat)) / 1000
                   END AS distance_km
            FROM posts p
            WHERE (:status IS NULL OR p.status = :status)
              AND (:species IS NULL OR p.species = :species)
              AND (:color IS NULL OR LOWER(p.color) LIKE LOWER(CONCAT('%', :color, '%')))
              AND (:city IS NULL OR LOWER(p.location_city) = LOWER(:city))
              AND (:neighborhood IS NULL OR LOWER(p.location_neighborhood) = LOWER(:neighborhood))
              AND (
                  :query IS NULL OR
                  LOWER(p.color) LIKE LOWER(CONCAT('%', :query, '%')) OR
                  LOWER(p.characteristics) LIKE LOWER(CONCAT('%', :query, '%')) OR
                  LOWER(p.observations) LIKE LOWER(CONCAT('%', :query, '%')) OR
                  LOWER(p.location_city) LIKE LOWER(CONCAT('%', :query, '%')) OR
                  LOWER(p.location_neighborhood) LIKE LOWER(CONCAT('%', :query, '%'))
              )
              AND (
                  :radiusMeters IS NULL OR :lat IS NULL OR :lng IS NULL
                  OR ST_DWithin(
                      p.point,
                      ST_SetSRID(ST_MakePoint(:lng, :lat), 4326)::geography,
                      :radiusMeters
                  )
              )
            """,
        countQuery = """
            SELECT COUNT(*)
            FROM posts p
            WHERE (:status IS NULL OR p.status = :status)
              AND (:species IS NULL OR p.species = :species)
              AND (:color IS NULL OR LOWER(p.color) LIKE LOWER(CONCAT('%', :color, '%')))
              AND (:city IS NULL OR LOWER(p.location_city) = LOWER(:city))
              AND (:neighborhood IS NULL OR LOWER(p.location_neighborhood) = LOWER(:neighborhood))
              AND (
                  :query IS NULL OR
                  LOWER(p.color) LIKE LOWER(CONCAT('%', :query, '%')) OR
                  LOWER(p.characteristics) LIKE LOWER(CONCAT('%', :query, '%')) OR
                  LOWER(p.observations) LIKE LOWER(CONCAT('%', :query, '%')) OR
                  LOWER(p.location_city) LIKE LOWER(CONCAT('%', :query, '%')) OR
                  LOWER(p.location_neighborhood) LIKE LOWER(CONCAT('%', :query, '%'))
              )
              AND (
                  :radiusMeters IS NULL OR :lat IS NULL OR :lng IS NULL
                  OR ST_DWithin(
                      p.point,
                      ST_SetSRID(ST_MakePoint(:lng, :lat), 4326)::geography,
                      :radiusMeters
                  )
              )
            """,
        nativeQuery = true
    )
    fun search(
        @Param("status") status: String?,
        @Param("species") species: String?,
        @Param("color") color: String?,
        @Param("city") city: String?,
        @Param("neighborhood") neighborhood: String?,
        @Param("query") query: String?,
        @Param("lat") lat: Double?,
        @Param("lng") lng: Double?,
        @Param("radiusMeters") radiusMeters: Double?,
        pageable: Pageable
    ): Page<PostWithDistanceProjection>
}

interface PostWithDistanceProjection {
    fun getId(): UUID
    fun getStatus(): String
    fun getOccurredAt(): java.time.Instant
    fun getSpecies(): String?
    fun getSize(): String?
    fun getColor(): String?
    fun getCharacteristics(): String?
    fun getObservations(): String?
    fun getHasCollar(): Boolean
    fun getInjured(): Boolean
    fun getInjuryDetails(): String?
    fun getContactAddress(): String?
    fun getContactPhone(): String?
    fun getOccurrenceType(): String
    fun getLocationNeighborhood(): String?
    fun getLocationCity(): String?
    fun getLocationState(): String?
    fun getLocationLatitude(): Double?
    fun getLocationLongitude(): Double?
    fun getDistanceKm(): Double?
}
