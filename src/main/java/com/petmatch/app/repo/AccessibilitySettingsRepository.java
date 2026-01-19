package com.petmatch.app.repo;

import com.petmatch.app.domain.AccessibilitySettings;
import com.petmatch.app.domain.User;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccessibilitySettingsRepository extends JpaRepository<AccessibilitySettings, UUID> {
  Optional<AccessibilitySettings> findByUser(User user);
}
