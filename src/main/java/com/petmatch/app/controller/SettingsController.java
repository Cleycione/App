package com.petmatch.app.controller;

import com.petmatch.app.domain.AccessibilitySettings;
import com.petmatch.app.domain.User;
import com.petmatch.app.dto.AccessibilitySettingsRequest;
import com.petmatch.app.service.CurrentUserService;
import com.petmatch.app.service.SettingsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/settings")
public class SettingsController {
  private final SettingsService settingsService;
  private final CurrentUserService currentUserService;

  public SettingsController(SettingsService settingsService, CurrentUserService currentUserService) {
    this.settingsService = settingsService;
    this.currentUserService = currentUserService;
  }

  @GetMapping("/accessibility")
  public ResponseEntity<AccessibilitySettings> getAccessibility() {
    User user = currentUserService.getCurrentUser();
    return ResponseEntity.ok(settingsService.getOrCreate(user));
  }

  @PostMapping("/accessibility")
  public ResponseEntity<AccessibilitySettings> updateAccessibility(@RequestBody AccessibilitySettingsRequest request) {
    User user = currentUserService.getCurrentUser();
    return ResponseEntity.ok(settingsService.update(user, request));
  }
}
