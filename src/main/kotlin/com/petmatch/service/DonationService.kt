package com.petmatch.service

import com.petmatch.dto.DonationCreateRequest
import com.petmatch.dto.DonationResponse
import com.petmatch.dto.DonationUpdateRequest
import com.petmatch.model.AgeRange
import com.petmatch.model.Donation
import com.petmatch.model.DonationPhoto
import com.petmatch.model.DonationStatus
import com.petmatch.model.LocationEmbeddable
import com.petmatch.model.PetSize
import com.petmatch.model.Species
import com.petmatch.repository.DonationPhotoRepository
import com.petmatch.repository.DonationRepository
import com.petmatch.repository.UserRepository
import com.petmatch.util.enumValueOrNull
import com.petmatch.util.enumValueOrThrow
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.time.ZoneOffset
import java.util.UUID

@Service
class DonationService(
    private val donationRepository: DonationRepository,
    private val userRepository: UserRepository,
    private val donationPhotoRepository: DonationPhotoRepository
) {
    fun create(userId: UUID, request: DonationCreateRequest): DonationResponse {
        val user = userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        val donation = Donation(
            user = user,
            petName = request.petName,
            species = enumValueOrThrow<Species>(request.species, "species"),
            size = enumValueOrThrow<PetSize>(request.size, "size"),
            ageRange = enumValueOrThrow<AgeRange>(request.ageRange, "ageRange"),
            location = LocationEmbeddable(
                neighborhood = request.neighborhood,
                city = request.city,
                state = request.state,
                latitude = request.latitude,
                longitude = request.longitude
            ),
            dewormed = request.dewormed,
            neutered = request.neutered,
            vaccinated = request.vaccinated,
            hasPreexistingCondition = request.hasPreexistingCondition,
            conditionDetails = request.conditionDetails,
            observations = request.observations,
            temperament = request.temperament,
            goodWithKids = request.goodWithKids,
            goodWithPets = request.goodWithPets,
            donorName = request.donorName,
            donorPhone = request.donorPhone,
            donorEmail = request.donorEmail,
            showPhone = request.showPhone,
            memberSince = request.memberSince,
            status = enumValueOrNull<DonationStatus>(request.status) ?: DonationStatus.ACTIVE,
            publishedDate = request.publishedDate
        )
        request.photos.forEach { donation.photos.add(DonationPhoto(donation = donation, url = it)) }
        return donationRepository.save(donation).toResponse(null)
    }

    fun update(userId: UUID, donationId: UUID, request: DonationUpdateRequest): DonationResponse {
        val donation = donationRepository.findById(donationId).orElseThrow { NoSuchElementException("Doação não encontrada") }
        if (donation.user.id != userId) throw IllegalArgumentException("Sem permissão para editar a doação")
        request.petName?.let { donation.petName = it }
        request.species?.let { donation.species = enumValueOrThrow<Species>(it, "species") }
        request.size?.let { donation.size = enumValueOrThrow<PetSize>(it, "size") }
        request.ageRange?.let { donation.ageRange = enumValueOrThrow<AgeRange>(it, "ageRange") }
        request.neighborhood?.let { donation.location.neighborhood = it }
        request.city?.let { donation.location.city = it }
        request.state?.let { donation.location.state = it }
        request.latitude?.let { donation.location.latitude = it }
        request.longitude?.let { donation.location.longitude = it }
        request.dewormed?.let { donation.dewormed = it }
        request.neutered?.let { donation.neutered = it }
        request.vaccinated?.let { donation.vaccinated = it }
        request.hasPreexistingCondition?.let { donation.hasPreexistingCondition = it }
        request.conditionDetails?.let { donation.conditionDetails = it }
        request.observations?.let { donation.observations = it }
        request.temperament?.let { donation.temperament = it }
        request.goodWithKids?.let { donation.goodWithKids = it }
        request.goodWithPets?.let { donation.goodWithPets = it }
        request.donorName?.let { donation.donorName = it }
        request.donorPhone?.let { donation.donorPhone = it }
        request.donorEmail?.let { donation.donorEmail = it }
        request.showPhone?.let { donation.showPhone = it }
        request.memberSince?.let { donation.memberSince = it }
        request.status?.let { donation.status = enumValueOrThrow<DonationStatus>(it, "status") }
        request.publishedDate?.let { donation.publishedDate = it }
        request.photos?.let {
            donation.photos.clear()
            it.forEach { url -> donation.photos.add(DonationPhoto(donation = donation, url = url)) }
        }
        return donationRepository.save(donation).toResponse(null)
    }

    fun get(donationId: UUID): DonationResponse =
        donationRepository.findById(donationId).orElseThrow { NoSuchElementException("Doação não encontrada") }
            .toResponse(null)

    fun delete(userId: UUID, donationId: UUID) {
        val donation = donationRepository.findById(donationId).orElseThrow { NoSuchElementException("Doação não encontrada") }
        if (donation.user.id != userId) throw IllegalArgumentException("Sem permissão para apagar a doação")
        donationRepository.delete(donation)
    }

    fun search(
        species: String?,
        size: String?,
        ageRange: String?,
        query: String?,
        status: String?,
        lat: Double?,
        lng: Double?,
        radiusKm: Double?,
        pageable: Pageable
    ): Page<DonationResponse> {
        val radiusMeters = radiusKm?.times(1000)
        val page = donationRepository.search(
            species = species?.uppercase(),
            size = size?.uppercase(),
            ageRange = ageRange?.uppercase(),
            query = query,
            status = status?.uppercase(),
            lat = lat,
            lng = lng,
            radiusMeters = radiusMeters,
            pageable = pageable
        )

        val ids = page.content.map { it.getId() }
        val photosByDonation = if (ids.isEmpty()) emptyMap() else
            donationPhotoRepository.findByDonationIdIn(ids).groupBy { it.donation.id }

        return page.map {
            DonationResponse(
                id = it.getId().toString(),
                petName = it.getPetName(),
                species = it.getSpecies(),
                size = it.getSize(),
                ageRange = it.getAgeRange(),
                photos = photosByDonation[it.getId()]?.map { p -> p.url } ?: emptyList(),
                dewormed = it.getDewormed(),
                neutered = it.getNeutered(),
                vaccinated = it.getVaccinated(),
                hasPreexistingCondition = it.getHasPreexistingCondition(),
                conditionDetails = it.getConditionDetails(),
                observations = it.getObservations(),
                temperament = it.getTemperament(),
                goodWithKids = it.getGoodWithKids(),
                goodWithPets = it.getGoodWithPets(),
                neighborhood = it.getLocationNeighborhood(),
                city = it.getLocationCity(),
                state = it.getLocationState(),
                latitude = it.getLocationLatitude(),
                longitude = it.getLocationLongitude(),
                distanceKm = it.getDistanceKm(),
                donorName = it.getDonorName(),
                donorPhone = it.getDonorPhone(),
                donorEmail = it.getDonorEmail(),
                showPhone = it.getShowPhone(),
                memberSince = it.getMemberSince().atOffset(ZoneOffset.UTC),
                status = it.getStatus(),
                publishedDate = it.getPublishedDate().atOffset(ZoneOffset.UTC)
            )
        }
    }

    private fun Donation.toResponse(distance: Double?): DonationResponse =
        DonationResponse(
            id = id.toString(),
            petName = petName,
            species = species.name,
            size = size.name,
            ageRange = ageRange.name,
            photos = photos.map { it.url },
            dewormed = dewormed,
            neutered = neutered,
            vaccinated = vaccinated,
            hasPreexistingCondition = hasPreexistingCondition,
            conditionDetails = conditionDetails,
            observations = observations,
            temperament = temperament,
            goodWithKids = goodWithKids,
            goodWithPets = goodWithPets,
            neighborhood = location.neighborhood,
            city = location.city,
            state = location.state,
            latitude = location.latitude,
            longitude = location.longitude,
            distanceKm = distance,
            donorName = donorName,
            donorPhone = donorPhone,
            donorEmail = donorEmail,
            showPhone = showPhone,
            memberSince = memberSince,
            status = status.name,
            publishedDate = publishedDate
        )
}
