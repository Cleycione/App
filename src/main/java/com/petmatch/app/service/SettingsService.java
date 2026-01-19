package com.petmatch.app.service;

import com.petmatch.app.domain.AccessibilitySettings;
import com.petmatch.app.domain.User;
import com.petmatch.app.dto.AccessibilitySettingsRequest;
import com.petmatch.app.repo.AccessibilitySettingsRepository;
import org.springframework.stereotype.Service;

@Service
public class SettingsService {
  private final AccessibilitySettingsRepository repository;

  public SettingsService(AccessibilitySettingsRepository repository) {
    this.repository = repository;
  }

  public AccessibilitySettings getOrCreate(User user) {
    return repository.findByUser(user)
      .orElseGet(() -> {
        AccessibilitySettings settings = new AccessibilitySettings();
        settings.setUser(user);
        return repository.save(settings);
      });
  }

  public AccessibilitySettings update(User user, AccessibilitySettingsRequest request) {
    AccessibilitySettings settings = getOrCreate(user);
    settings.setDarkMode(request.isDarkMode());
    settings.setFontScale(request.getFontScale());
    settings.setHighContrast(request.isHighContrast());
    return repository.save(settings);
  }
}
