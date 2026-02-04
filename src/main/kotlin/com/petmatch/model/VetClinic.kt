package com.petmatch.model

import com.petmatch.util.GeoPointListener
import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.ElementCollection
import jakarta.persistence.CollectionTable
import jakarta.persistence.Entity
import jakarta.persistence.EntityListeners
import jakarta.persistence.AttributeOverride
import jakarta.persistence.AttributeOverrides
import jakarta.persistence.Embedded
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import org.locationtech.jts.geom.Point

@Entity
@Table(name = "vet_clinics")
@EntityListeners(GeoPointListener::class)
class VetClinic(
    @Column(nullable = false)
    var name: String,
    @Column(nullable = false)
    var type: String,
    var photoUrl: String? = null,
    @Column(nullable = false)
    var rating: Double = 0.0,
    @Column(nullable = false)
    var reviewCount: Int = 0,
    @AttributeOverrides(
        AttributeOverride(name = "neighborhood", column = Column(name = "location_neighborhood")),
        AttributeOverride(name = "city", column = Column(name = "location_city")),
        AttributeOverride(name = "state", column = Column(name = "location_state")),
        AttributeOverride(name = "address", column = Column(name = "location_address")),
        AttributeOverride(name = "latitude", column = Column(name = "location_latitude")),
        AttributeOverride(name = "longitude", column = Column(name = "location_longitude"))
    )
    @Embedded
    var location: LocationEmbeddable = LocationEmbeddable(),
    @Column(columnDefinition = "geography(Point,4326)")
    var point: Point? = null,
    @ElementCollection
    @CollectionTable(
        name = "vet_clinics_specialties",
        joinColumns = [jakarta.persistence.JoinColumn(name = "vet_clinic_id")]
    )
    @Column(name = "specialties")
    var specialties: MutableSet<String> = mutableSetOf(),
    @Column(nullable = false)
    var emergency24h: Boolean = false,
    @Column(nullable = false)
    var acceptsEmergency: Boolean = false,
    var description: String? = null,
    var phone: String? = null,
    @Column(nullable = false)
    var showPhone: Boolean = true,
    var hours: String? = null
) : AuditedEntity(), GeoLocated {

    @OneToMany(mappedBy = "vetClinic", cascade = [CascadeType.ALL], orphanRemoval = true)
    var photos: MutableList<VetPhoto> = mutableListOf()

    @OneToMany(mappedBy = "vetClinic", cascade = [CascadeType.ALL], orphanRemoval = true)
    var reviews: MutableList<VetReview> = mutableListOf()

    override fun getLatitude(): Double? = location.latitude
    override fun getLongitude(): Double? = location.longitude
    override fun setGeoPoint(point: Point?) {
        this.point = point
    }
}
