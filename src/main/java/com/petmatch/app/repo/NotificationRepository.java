package com.petmatch.app.repo;

import com.petmatch.app.domain.Notification;
import com.petmatch.app.domain.User;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, UUID> {
  List<Notification> findByUserOrderByCreatedAtDesc(User user);
}
