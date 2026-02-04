package com.petmatch.service

import com.petmatch.dto.ChatMessageRequest
import com.petmatch.dto.ChatMessageResponse
import com.petmatch.dto.MentionResponse
import com.petmatch.model.ChatMessage
import com.petmatch.model.UserMention
import com.petmatch.repository.ChatMessageRepository
import com.petmatch.repository.UserMentionRepository
import com.petmatch.repository.UserRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.time.OffsetDateTime
import java.util.UUID

@Service
class CommunityService(
    private val chatMessageRepository: ChatMessageRepository,
    private val userMentionRepository: UserMentionRepository,
    private val userRepository: UserRepository
) {
    fun listMessages(pageable: Pageable): Page<ChatMessageResponse> =
        chatMessageRepository.findAllByOrderByTimestampDesc(pageable).map { it.toResponse() }

    fun postMessage(userId: UUID, request: ChatMessageRequest): ChatMessageResponse {
        val user = userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        val message = ChatMessage(
            user = user,
            userName = user.name,
            userAvatar = null,
            message = request.message,
            timestamp = OffsetDateTime.now(),
            mentions = request.mentions.toMutableSet(),
            imageUrl = request.imageUrl,
            isPinned = request.isPinned
        )
        val saved = chatMessageRepository.save(message)
        request.mentions.forEach { mention ->
            val mentionedUser = when {
                mention.contains("@") -> userRepository.findByEmail(mention).orElse(null)
                else -> userRepository.findByNameIgnoreCase(mention).orElse(null)
            }
            if (mentionedUser != null) {
                userMentionRepository.save(UserMention(user = mentionedUser, message = saved))
            }
        }
        return saved.toResponse()
    }

    fun listMentions(userId: UUID, pageable: Pageable): Page<MentionResponse> =
        userMentionRepository.findByUserId(userId, pageable).map {
            MentionResponse(
                id = it.id.toString(),
                messageId = it.message.id.toString(),
                messagePreview = it.message.message.take(120),
                timestamp = it.message.timestamp.toString(),
                read = it.read
            )
        }

    fun markMentionRead(mentionId: UUID) {
        val mention = userMentionRepository.findById(mentionId)
            .orElseThrow { NoSuchElementException("Menção não encontrada") }
        mention.read = true
        userMentionRepository.save(mention)
    }

    fun markAllMentionsRead(userId: UUID) {
        val mentions = userMentionRepository.findByUserIdAndReadFalse(userId)
        if (mentions.isEmpty()) return
        mentions.forEach { it.read = true }
        userMentionRepository.saveAll(mentions)
    }

    private fun ChatMessage.toResponse() = ChatMessageResponse(
        id = id.toString(),
        userId = user.id.toString(),
        userName = userName,
        userAvatar = userAvatar,
        message = message,
        timestamp = timestamp.toString(),
        mentions = mentions.toList(),
        imageUrl = imageUrl,
        isPinned = isPinned
    )
}
