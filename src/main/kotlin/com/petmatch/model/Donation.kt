package com.petmatch.model

import com.petmatch.util.GeoPointListener
import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Embedded
import jakarta.persistence.AttributeOverride
import jakarta.persistence.AttributeOverrides
import jakarta.persistence.Entity
import jakarta.persistence.EntityListeners
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import org.locationtech.jts.geom.Point
import java.time.OffsetDateTime

@Entity
@Table(name = "donations")
@EntityListeners(GeoPointListener::class)
class Donation(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    var user: User,
    @Column(nullable = false)
    var petName: String,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var species: Species,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var size: PetSize,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var ageRange: AgeRange,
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
    @Column(nullable = false)
    var dewormed: Boolean = false,
    @Column(nullable = false)
    var neutered: Boolean = false,
    @Column(nullable = false)
    var vaccinated: Boolean = false,
    @Column(nullable = false)
    var hasPreexistingCondition: Boolean = false,
    var conditionDetails: String? = null,
    var observations: String? = null,
    var temperament: String? = null,
    @Column(nullable = false)
    var goodWithKids: Boolean = false,
    @Column(nullable = false)
    var goodWithPets: Boolean = false,
    @Column(nullable = false)
    var donorName: String,
    var donorPhone: String? = null,
    var donorEmail: String? = null,
    @Column(nullable = false)
    var showPhone: Boolean = true,
    @Column(nullable = false)
    var memberSince: OffsetDateTime,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: DonationStatus = DonationStatus.ACTIVE,
    @Column(nullable = false)
    var publishedDate: OffsetDateTime
) : AuditedEntity(), GeoLocated {

    @OneToMany(mappedBy = "donation", cascade = [CascadeType.ALL], orphanRemoval = true)
    var photos: MutableList<DonationPhoto> = mutableListOf()

    override fun getLatitude(): Double? = location.latitude
    override fun getLongitude(): Double? = location.longitude
    override fun setGeoPoint(point: Point?) {
        this.point = point
    }
}
