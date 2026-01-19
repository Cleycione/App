package com.petmatch.app.repo;

import com.petmatch.app.domain.DeviceToken;
import com.petmatch.app.domain.User;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceTokenRepository extends JpaRepository<DeviceToken, UUID> {
  Optional<DeviceToken> findByToken(String token);
  List<DeviceToken> findByUser(User user);
}
