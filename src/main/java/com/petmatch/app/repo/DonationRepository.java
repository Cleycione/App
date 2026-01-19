package com.petmatch.app.repo;

import com.petmatch.app.domain.Donation;
import com.petmatch.app.domain.User;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DonationRepository extends JpaRepository<Donation, UUID> {
  List<Donation> findByDonor(User donor);
}
