package com.petmatch.app.repo;

import com.petmatch.app.domain.CaregiverProfile;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CaregiverProfileRepository extends JpaRepository<CaregiverProfile, UUID> {
}
