package com.petmatch.service

import com.petmatch.dto.OwnerClaimRequest
import com.petmatch.dto.OwnerClaimResponse
import com.petmatch.dto.PostCreateRequest
import com.petmatch.dto.PostResponse
import com.petmatch.dto.PostUpdateRequest
import com.petmatch.dto.PostUpdateResponse
import com.petmatch.model.ClaimStatus
import com.petmatch.model.LocationEmbeddable
import com.petmatch.model.OccurrenceType
import com.petmatch.model.OwnerClaim
import com.petmatch.model.Post
import com.petmatch.model.PostPhoto
import com.petmatch.model.PostStatus
import com.petmatch.model.PostUpdate
import com.petmatch.model.Species
import com.petmatch.model.PetSize
import com.petmatch.repository.OwnerClaimRepository
import com.petmatch.repository.PostRepository
import com.petmatch.repository.PostPhotoRepository
import com.petmatch.repository.UserRepository
import com.petmatch.util.enumValueOrNull
import com.petmatch.util.enumValueOrThrow
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.time.ZoneOffset
import java.util.UUID

@Service
class PostService(
    private val postRepository: PostRepository,
    private val userRepository: UserRepository,
    private val ownerClaimRepository: OwnerClaimRepository,
    private val postPhotoRepository: PostPhotoRepository
) {
    fun create(userId: UUID, request: PostCreateRequest): PostResponse {
        val user = userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        val post = Post(
            user = user,
            status = parsePostStatus(request.status),
            location = LocationEmbeddable(
                neighborhood = request.neighborhood,
                city = request.city,
                state = request.state,
                latitude = request.latitude,
                longitude = request.longitude
            ),
            occurredAt = request.occurredAt,
            species = parseSpecies(request.species),
            size = parsePetSize(request.size),
            color = request.color,
            characteristics = request.characteristics,
            observations = request.observations,
            hasCollar = request.hasCollar,
            injured = request.injured,
            injuryDetails = request.injuryDetails,
            contactAddress = request.contactAddress,
            contactPhone = request.contactPhone,
            occurrenceType = parseOccurrenceType(request.occurrenceType)
        )
        request.photos.forEach { post.photos.add(PostPhoto(post = post, url = it)) }
        post.updates.add(PostUpdate(post = post, message = "Publicado"))
        return postRepository.save(post).toResponse(null)
    }

    fun update(userId: UUID, postId: UUID, request: PostUpdateRequest): PostResponse {
        val post = postRepository.findById(postId).orElseThrow { NoSuchElementException("Post não encontrado") }
        if (post.user.id != userId) {
            throw IllegalArgumentException("Sem permissão para editar o post")
        }
        if ((request.latitude == null) != (request.longitude == null)) {
            throw IllegalArgumentException("Latitude e longitude devem ser informadas juntas")
        }
        request.status?.let { post.status = parsePostStatus(it) }
        request.neighborhood?.let { post.location.neighborhood = it }
        request.city?.let { post.location.city = it }
        request.state?.let { post.location.state = it }
        request.latitude?.let { post.location.latitude = it }
        request.longitude?.let { post.location.longitude = it }
        request.occurredAt?.let { post.occurredAt = it }
        request.species?.let { post.species = parseSpecies(it) }
        request.size?.let { post.size = parsePetSize(it) }
        request.color?.let { post.color = it }
        request.characteristics?.let { post.characteristics = it }
        request.observations?.let { post.observations = it }
        request.hasCollar?.let { post.hasCollar = it }
        request.injured?.let { post.injured = it }
        request.injuryDetails?.let { post.injuryDetails = it }
        request.contactAddress?.let { post.contactAddress = it }
        request.contactPhone?.let { post.contactPhone = it }
        request.occurrenceType?.let { post.occurrenceType = parseOccurrenceType(it) }
        request.photos?.let {
            post.photos.clear()
            it.forEach { url -> post.photos.add(PostPhoto(post = post, url = url)) }
        }
        post.updates.add(PostUpdate(post = post, message = "Atualizado"))
        return postRepository.save(post).toResponse(null)
    }

    fun get(postId: UUID): PostResponse =
        postRepository.findById(postId).orElseThrow { NoSuchElementException("Post não encontrado") }.toResponse(null)

    fun delete(userId: UUID, postId: UUID) {
        val post = postRepository.findById(postId).orElseThrow { NoSuchElementException("Post não encontrado") }
        if (post.user.id != userId) throw IllegalArgumentException("Sem permissão para apagar o post")
        postRepository.delete(post)
    }

    fun search(
        status: String?,
        radiusKm: Double?,
        query: String?,
        neighborhood: String?,
        city: String?,
        color: String?,
        species: String?,
        lat: Double?,
        lng: Double?,
        pageable: Pageable
    ): Page<PostResponse> {
        val radiusMeters = radiusKm?.times(1000)
        val page = postRepository.search(
            status = status?.uppercase(),
            species = species?.uppercase(),
            color = color,
            city = city,
            neighborhood = neighborhood,
            query = query,
            lat = lat,
            lng = lng,
            radiusMeters = radiusMeters,
            pageable = pageable
        )

        val ids = page.content.map { it.getId() }
        val photosByPost = if (ids.isEmpty()) emptyMap() else
            postPhotoRepository.findByPostIdIn(ids).groupBy { it.post.id }

        return page.map {
            PostResponse(
                id = it.getId().toString(),
                status = it.getStatus(),
                photos = photosByPost[it.getId()]?.map { p -> p.url } ?: emptyList(),
                neighborhood = it.getLocationNeighborhood(),
                city = it.getLocationCity(),
                state = it.getLocationState(),
                latitude = it.getLocationLatitude(),
                longitude = it.getLocationLongitude(),
                distanceKm = it.getDistanceKm(),
                occurredAt = it.getOccurredAt().atOffset(ZoneOffset.UTC),
                species = it.getSpecies(),
                size = it.getSize(),
                color = it.getColor(),
                characteristics = it.getCharacteristics(),
                observations = it.getObservations(),
                hasCollar = it.getHasCollar(),
                injured = it.getInjured(),
                injuryDetails = it.getInjuryDetails(),
                contactAddress = it.getContactAddress(),
                contactPhone = it.getContactPhone(),
                occurrenceType = it.getOccurrenceType(),
                updates = emptyList()
            )
        }
    }

    fun addUpdate(userId: UUID, postId: UUID, message: String): PostUpdateResponse {
        val post = postRepository.findById(postId).orElseThrow { NoSuchElementException("Post não encontrado") }
        if (post.user.id != userId) throw IllegalArgumentException("Sem permissão para atualizar o post")
        val update = PostUpdate(post = post, message = message)
        post.updates.add(update)
        postRepository.save(post)
        return PostUpdateResponse(update.id.toString(), update.message, update.createdAt)
    }

    fun timeline(postId: UUID): List<PostUpdateResponse> {
        val post = postRepository.findById(postId).orElseThrow { NoSuchElementException("Post não encontrado") }
        return post.updates.sortedBy { it.createdAt }.map {
            PostUpdateResponse(it.id.toString(), it.message, it.createdAt)
        }
    }

    fun createOwnerClaim(userId: UUID, postId: UUID, request: OwnerClaimRequest): OwnerClaimResponse {
        val user = userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        val post = postRepository.findById(postId).orElseThrow { NoSuchElementException("Post não encontrado") }
        val claim = OwnerClaim(
            post = post,
            user = user,
            animalName = request.animalName,
            specificCharacteristics = request.specificCharacteristics,
            lastSeenInfo = request.lastSeenInfo,
            proofPhotoUrl = request.proofPhotoUrl,
            additionalInfo = request.additionalInfo,
            status = ClaimStatus.PENDENTE
        )
        return ownerClaimRepository.save(claim).toResponse()
    }

    fun updateClaimStatus(userId: UUID, claimId: UUID, status: ClaimStatus): OwnerClaimResponse {
        val claim = ownerClaimRepository.findById(claimId).orElseThrow { NoSuchElementException("Solicitação não encontrada") }
        if (claim.post.user.id != userId) {
            throw IllegalArgumentException("Sem permissão para aprovar/rejeitar")
        }
        claim.status = status
        return ownerClaimRepository.save(claim).toResponse()
    }

    fun listClaims(postId: UUID): List<OwnerClaimResponse> =
        ownerClaimRepository.findByPostId(postId).map { it.toResponse() }

    private fun Post.toResponse(distance: Double?): PostResponse =
        PostResponse(
            id = id.toString(),
            status = status.name,
            photos = photos.map { it.url },
            neighborhood = location.neighborhood,
            city = location.city,
            state = location.state,
            latitude = location.latitude,
            longitude = location.longitude,
            distanceKm = distance,
            occurredAt = occurredAt,
            species = species?.name,
            size = size?.name,
            color = color,
            characteristics = characteristics,
            observations = observations,
            hasCollar = hasCollar,
            injured = injured,
            injuryDetails = injuryDetails,
            contactAddress = contactAddress,
            contactPhone = contactPhone,
            occurrenceType = occurrenceType.name,
            updates = updates.sortedBy { it.createdAt }.map {
                PostUpdateResponse(it.id.toString(), it.message, it.createdAt)
            }
        )

    private fun OwnerClaim.toResponse() = OwnerClaimResponse(
        id = id.toString(),
        postId = post.id.toString(),
        userId = user.id.toString(),
        animalName = animalName,
        specificCharacteristics = specificCharacteristics,
        lastSeenInfo = lastSeenInfo,
        proofPhotoUrl = proofPhotoUrl,
        additionalInfo = additionalInfo,
        status = status.name
    )

    private fun parsePostStatus(value: String): PostStatus =
        when (normalize(value)) {
            "LOST" -> PostStatus.LOST
            "FOUND" -> PostStatus.FOUND
            "CARE" -> PostStatus.CARE
            "RESOLVED" -> PostStatus.RESOLVED
            "URGENT" -> PostStatus.URGENT
            else -> throw IllegalArgumentException("Valor inválido para status: $value")
        }

    private fun parseOccurrenceType(value: String): OccurrenceType =
        when (normalize(value)) {
            "PERDI", "LOST" -> OccurrenceType.PERDI
            "ENCONTREI", "FOUND" -> OccurrenceType.ENCONTREI
            else -> throw IllegalArgumentException("Valor inválido para occurrenceType: $value")
        }

    private fun parseSpecies(value: String?): Species? {
        if (value.isNullOrBlank()) return null
        return when (normalize(value)) {
            "CACHORRO", "DOG" -> Species.CACHORRO
            "GATO", "CAT" -> Species.GATO
            "OUTRO", "OTHER" -> Species.OUTRO
            else -> throw IllegalArgumentException("Valor inválido para species: $value")
        }
    }

    private fun parsePetSize(value: String?): PetSize? {
        if (value.isNullOrBlank()) return null
        return when (normalize(value)) {
            "PEQUENO", "SMALL" -> PetSize.PEQUENO
            "MEDIO", "MEDIUM" -> PetSize.MEDIO
            "GRANDE", "LARGE" -> PetSize.GRANDE
            else -> throw IllegalArgumentException("Valor inválido para size: $value")
        }
    }

    private fun normalize(value: String): String =
        value.trim().uppercase()
            .replace("Á", "A")
            .replace("Ã", "A")
            .replace("Â", "A")
            .replace("À", "A")
            .replace("É", "E")
            .replace("Ê", "E")
            .replace("Í", "I")
            .replace("Ó", "O")
            .replace("Ô", "O")
            .replace("Õ", "O")
            .replace("Ú", "U")
            .replace("Ç", "C")
}
