package com.petmatch.app.repo;

import com.petmatch.app.domain.PartnerProduct;
import com.petmatch.app.domain.PartnerProfile;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PartnerProductRepository extends JpaRepository<PartnerProduct, UUID> {
  List<PartnerProduct> findByPartner(PartnerProfile partner);
}
