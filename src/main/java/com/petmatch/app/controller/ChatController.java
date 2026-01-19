package com.petmatch.app.controller;

import com.petmatch.app.domain.ChatMessage;
import com.petmatch.app.domain.ChatRoom;
import com.petmatch.app.domain.ChatRoomType;
import com.petmatch.app.domain.User;
import com.petmatch.app.dto.ChatMessageRequest;
import com.petmatch.app.dto.ChatMessageResponse;
import com.petmatch.app.repo.UserRepository;
import com.petmatch.app.service.ChatService;
import java.security.Principal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatController {
  private final ChatService chatService;
  private final UserRepository userRepository;
  private final SimpMessagingTemplate messagingTemplate;

  public ChatController(ChatService chatService,
                        UserRepository userRepository,
                        SimpMessagingTemplate messagingTemplate) {
    this.chatService = chatService;
    this.userRepository = userRepository;
    this.messagingTemplate = messagingTemplate;
  }

  @PostMapping("/rooms/community")
  public ChatRoom getCommunityRoom() {
    return chatService.getOrCreateCommunityRoom();
  }

  @GetMapping("/rooms/{roomId}/messages")
  public List<ChatMessageResponse> listMessages(@PathVariable UUID roomId) {
    return chatService.listMessages(roomId).stream()
      .map(this::toResponse)
      .collect(Collectors.toList());
  }

  @MessageMapping("/chat.send")
  public void sendMessage(ChatMessageRequest request, Principal principal) {
    User user = userRepository.findByEmail(principal.getName())
      .orElseThrow(() -> new IllegalArgumentException("User not found"));

    ChatMessage message = chatService.sendMessage(user, request.getRoomId(), request.getContent());
    ChatRoom room = message.getRoom();

    ChatMessageResponse response = toResponse(message);
    if (room.getType() == ChatRoomType.COMMUNITY) {
      messagingTemplate.convertAndSend("/topic/community", response);
    } else {
      messagingTemplate.convertAndSend("/topic/rooms/" + room.getId(), response);
    }
  }

  private ChatMessageResponse toResponse(ChatMessage message) {
    return new ChatMessageResponse(
      message.getId(),
      message.getRoom().getId(),
      message.getSender().getId(),
      message.getContent(),
      message.getCreatedAt()
    );
  }
}
