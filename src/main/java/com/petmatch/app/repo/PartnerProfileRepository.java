package com.petmatch.app.repo;

import com.petmatch.app.domain.PartnerProfile;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PartnerProfileRepository extends JpaRepository<PartnerProfile, UUID> {
}
