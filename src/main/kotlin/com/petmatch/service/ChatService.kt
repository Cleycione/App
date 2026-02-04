package com.petmatch.service

import com.petmatch.dto.ChatMessageCreateRequest
import com.petmatch.dto.ChatMessageItemResponse
import com.petmatch.dto.ChatResponse
import com.petmatch.model.PrivateChatMessage
import com.petmatch.repository.PrivateChatMessageRepository
import com.petmatch.repository.PrivateChatRepository
import com.petmatch.repository.UserRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class ChatService(
    private val chatRepository: PrivateChatRepository,
    private val chatMessageRepository: PrivateChatMessageRepository,
    private val userRepository: UserRepository
) {
    fun listChats(userId: UUID, pageable: Pageable): Page<ChatResponse> =
        chatRepository.findByParticipant(userId, pageable).map { ChatResponse(it.id.toString()) }

    fun listMessages(userId: UUID, chatId: UUID, pageable: Pageable): Page<ChatMessageItemResponse> {
        val chat = chatRepository.findById(chatId).orElseThrow { NoSuchElementException("Chat não encontrado") }
        if (chat.participants.none { it.id == userId }) {
            throw IllegalArgumentException("Sem permissão")
        }
        return chatMessageRepository.findByChatIdOrderByCreatedAtAsc(chatId, pageable).map {
            ChatMessageItemResponse(
                id = it.id.toString(),
                type = it.type,
                content = it.content,
                createdAt = it.createdAt.toString()
            )
        }
    }

    fun sendMessage(userId: UUID, chatId: UUID, request: ChatMessageCreateRequest): String {
        val user = userRepository.findById(userId).orElseThrow { NoSuchElementException("Usuário não encontrado") }
        val chat = chatRepository.findById(chatId).orElseThrow { NoSuchElementException("Chat não encontrado") }
        if (chat.participants.none { it.id == userId }) {
            throw IllegalArgumentException("Sem permissão")
        }
        val saved = chatMessageRepository.save(
            PrivateChatMessage(
                chat = chat,
                user = user,
                type = request.type,
                content = request.content
            )
        )
        return saved.id.toString()
    }
}
