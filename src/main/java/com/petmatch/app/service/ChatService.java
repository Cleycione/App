package com.petmatch.app.service;

import com.petmatch.app.domain.ChatMessage;
import com.petmatch.app.domain.ChatRoom;
import com.petmatch.app.domain.ChatRoomType;
import com.petmatch.app.domain.NotificationType;
import com.petmatch.app.domain.User;
import com.petmatch.app.repo.ChatMessageRepository;
import com.petmatch.app.repo.ChatRoomRepository;
import com.petmatch.app.repo.UserRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
  private static final Pattern MENTION_PATTERN = Pattern.compile("@([A-Za-z0-9_.-]+)");

  private final ChatRoomRepository chatRoomRepository;
  private final ChatMessageRepository chatMessageRepository;
  private final UserRepository userRepository;
  private final NotificationService notificationService;

  public ChatService(ChatRoomRepository chatRoomRepository,
                     ChatMessageRepository chatMessageRepository,
                     UserRepository userRepository,
                     NotificationService notificationService) {
    this.chatRoomRepository = chatRoomRepository;
    this.chatMessageRepository = chatMessageRepository;
    this.userRepository = userRepository;
    this.notificationService = notificationService;
  }

  public ChatRoom getOrCreateCommunityRoom() {
    return chatRoomRepository.findByType(ChatRoomType.COMMUNITY)
      .orElseGet(() -> {
        ChatRoom room = new ChatRoom();
        room.setType(ChatRoomType.COMMUNITY);
        room.setTitle("Community");
        return chatRoomRepository.save(room);
      });
  }

  public ChatMessage sendMessage(User sender, UUID roomId, String content) {
    ChatRoom room = chatRoomRepository.findById(roomId)
      .orElseThrow(() -> new IllegalArgumentException("Room not found"));

    ChatMessage message = new ChatMessage();
    message.setRoom(room);
    message.setSender(sender);
    message.setContent(content);

    List<String> mentioned = resolveMentions(content, sender);
    message.setMentionedUserIds(mentioned);

    if (room.getType() == ChatRoomType.COMMUNITY) {
      notificationService.notifyAllUsers(NotificationType.MESSAGE,
        "Community message", sender.getName() + ": " + content);
    }

    return chatMessageRepository.save(message);
  }

  public List<ChatMessage> listMessages(UUID roomId) {
    ChatRoom room = chatRoomRepository.findById(roomId)
      .orElseThrow(() -> new IllegalArgumentException("Room not found"));
    return chatMessageRepository.findByRoomOrderByCreatedAtAsc(room);
  }

  private List<String> resolveMentions(String content, User sender) {
    List<String> mentions = new ArrayList<>();
    Matcher matcher = MENTION_PATTERN.matcher(content);
    while (matcher.find()) {
      String name = matcher.group(1);
      userRepository.findByNameIgnoreCase(name).ifPresent(user -> {
        mentions.add(user.getId().toString());
        if (!user.getId().equals(sender.getId())) {
          notificationService.create(user, NotificationType.MENTION,
            "You were mentioned", sender.getName() + " mentioned you in community chat", null);
        }
      });
    }
    return mentions;
  }
}
