package com.petmatch.app.repo;

import com.petmatch.app.domain.ChatParticipant;
import com.petmatch.app.domain.ChatRoom;
import com.petmatch.app.domain.User;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatParticipantRepository extends JpaRepository<ChatParticipant, UUID> {
  List<ChatParticipant> findByRoom(ChatRoom room);
  List<ChatParticipant> findByUser(User user);
}
