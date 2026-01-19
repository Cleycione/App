package com.petmatch.app.repo;

import com.petmatch.app.domain.TrustedDevice;
import com.petmatch.app.domain.User;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrustedDeviceRepository extends JpaRepository<TrustedDevice, UUID> {
  List<TrustedDevice> findByUser(User user);
}
