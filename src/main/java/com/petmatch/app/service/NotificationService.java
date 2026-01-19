package com.petmatch.app.service;

import com.petmatch.app.domain.Notification;
import com.petmatch.app.domain.NotificationType;
import com.petmatch.app.domain.User;
import com.petmatch.app.repo.NotificationRepository;
import com.petmatch.app.repo.UserRepository;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
  private final NotificationRepository notificationRepository;
  private final FcmService fcmService;
  private final UserRepository userRepository;

  public NotificationService(NotificationRepository notificationRepository,
                             FcmService fcmService,
                             UserRepository userRepository) {
    this.notificationRepository = notificationRepository;
    this.fcmService = fcmService;
    this.userRepository = userRepository;
  }

  public Notification create(User user, NotificationType type, String title, String body, String dataJson) {
    Notification notification = new Notification();
    notification.setUser(user);
    notification.setNotificationType(type);
    notification.setTitle(title);
    notification.setBody(body);
    notification.setDataJson(dataJson);
    notification.setRead(false);

    Notification saved = notificationRepository.save(notification);
    fcmService.sendToUser(user, title, body, Map.of("notificationId", saved.getId().toString()));
    return saved;
  }

  public void notifyAllUsers(NotificationType type, String title, String body) {
    userRepository.findAll().forEach(user -> create(user, type, title, body, null));
  }

  public List<Notification> list(User user) {
    return notificationRepository.findByUserOrderByCreatedAtDesc(user);
  }

  public Notification markRead(User user, UUID id) {
    Notification notification = notificationRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Notification not found"));

    if (!notification.getUser().getId().equals(user.getId())) {
      throw new IllegalArgumentException("Forbidden");
    }

    notification.setRead(true);
    return notificationRepository.save(notification);
  }
}
