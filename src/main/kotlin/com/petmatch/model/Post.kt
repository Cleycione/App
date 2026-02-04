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
@Table(name = "posts")
@EntityListeners(GeoPointListener::class)
class Post(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    var user: User,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: PostStatus,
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
    var occurredAt: OffsetDateTime,
    @Enumerated(EnumType.STRING)
    var species: Species? = null,
    @Enumerated(EnumType.STRING)
    var size: PetSize? = null,
    var color: String? = null,
    var characteristics: String? = null,
    var observations: String? = null,
    @Column(nullable = false)
    var hasCollar: Boolean = false,
    @Column(nullable = false)
    var injured: Boolean = false,
    var injuryDetails: String? = null,
    var contactAddress: String? = null,
    var contactPhone: String? = null,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var occurrenceType: OccurrenceType
) : AuditedEntity(), GeoLocated {

    @OneToMany(mappedBy = "post", cascade = [CascadeType.ALL], orphanRemoval = true)
    var photos: MutableList<PostPhoto> = mutableListOf()

    @OneToMany(mappedBy = "post", cascade = [CascadeType.ALL], orphanRemoval = true)
    var updates: MutableList<PostUpdate> = mutableListOf()

    override fun getLatitude(): Double? = location.latitude
    override fun getLongitude(): Double? = location.longitude
    override fun setGeoPoint(point: Point?) {
        this.point = point
    }
}
