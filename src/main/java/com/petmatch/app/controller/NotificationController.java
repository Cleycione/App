package com.petmatch.app.controller;

import com.petmatch.app.domain.Notification;
import com.petmatch.app.domain.User;
import com.petmatch.app.dto.NotificationResponse;
import com.petmatch.app.service.CurrentUserService;
import com.petmatch.app.service.NotificationService;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
  private final NotificationService notificationService;
  private final CurrentUserService currentUserService;

  public NotificationController(NotificationService notificationService,
                                CurrentUserService currentUserService) {
    this.notificationService = notificationService;
    this.currentUserService = currentUserService;
  }

  @GetMapping
  public ResponseEntity<List<NotificationResponse>> list() {
    User user = currentUserService.getCurrentUser();
    List<NotificationResponse> responses = notificationService.list(user).stream()
      .map(this::toResponse)
      .collect(Collectors.toList());
    return ResponseEntity.ok(responses);
  }

  @PostMapping("/{id}/read")
  public ResponseEntity<NotificationResponse> markRead(@PathVariable UUID id) {
    User user = currentUserService.getCurrentUser();
    Notification notification = notificationService.markRead(user, id);
    return ResponseEntity.ok(toResponse(notification));
  }

  private NotificationResponse toResponse(Notification notification) {
    return new NotificationResponse(notification.getId(), notification.getType(),
      notification.getTitle(), notification.getBody(), notification.isRead(), notification.getCreatedAt());
  }
}
