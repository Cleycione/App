package com.petmatch.app.repo;

import com.petmatch.app.domain.ChatMessage;
import com.petmatch.app.domain.ChatRoom;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, UUID> {
  List<ChatMessage> findByRoomOrderByCreatedAtAsc(ChatRoom room);
}
