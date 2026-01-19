package com.petmatch.app.repo;

import com.petmatch.app.domain.VetClinicProfile;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VetClinicProfileRepository extends JpaRepository<VetClinicProfile, UUID> {
}
