package com.petmatch.app.repo;

import com.petmatch.app.domain.ChatRoom;
import com.petmatch.app.domain.ChatRoomType;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatRoomRepository extends JpaRepository<ChatRoom, UUID> {
  Optional<ChatRoom> findByType(ChatRoomType type);
}
