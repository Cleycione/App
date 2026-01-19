package com.petmatch.app.service;

import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.Notification;
import com.petmatch.app.domain.DeviceToken;
import com.petmatch.app.domain.User;
import com.petmatch.app.repo.DeviceTokenRepository;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class FcmService {
  private static final Logger logger = LoggerFactory.getLogger(FcmService.class);

  private final FirebaseMessaging firebaseMessaging;
  private final DeviceTokenRepository deviceTokenRepository;

  public FcmService(FirebaseMessaging firebaseMessaging, DeviceTokenRepository deviceTokenRepository) {
    this.firebaseMessaging = firebaseMessaging;
    this.deviceTokenRepository = deviceTokenRepository;
  }

  public void sendToUser(User user, String title, String body, Map<String, String> data) {
    List<DeviceToken> tokens = deviceTokenRepository.findByUser(user);
    for (DeviceToken token : tokens) {
      try {
        Message.Builder builder = Message.builder()
          .setToken(token.getToken())
          .setNotification(Notification.builder().setTitle(title).setBody(body).build());

        if (data != null) {
          builder.putAllData(data);
        }

        firebaseMessaging.send(builder.build());
      } catch (Exception ex) {
        logger.warn("Failed to send FCM notification", ex);
      }
    }
  }
}
