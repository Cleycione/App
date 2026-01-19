package com.petmatch.app.service;

import com.petmatch.app.domain.PartnerProduct;
import com.petmatch.app.domain.PartnerProfile;
import com.petmatch.app.domain.User;
import com.petmatch.app.dto.PartnerProductRequest;
import com.petmatch.app.dto.PartnerProfileRequest;
import com.petmatch.app.repo.PartnerProductRepository;
import com.petmatch.app.repo.PartnerProfileRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class PartnerService {
  private final PartnerProfileRepository partnerRepository;
  private final PartnerProductRepository productRepository;

  public PartnerService(PartnerProfileRepository partnerRepository, PartnerProductRepository productRepository) {
    this.partnerRepository = partnerRepository;
    this.productRepository = productRepository;
  }

  public PartnerProfile create(User user, PartnerProfileRequest request) {
    PartnerProfile profile = new PartnerProfile();
    profile.setUser(user);
    profile.setBusinessName(request.getBusinessName());
    profile.setDescription(request.getDescription());
    profile.setLocationLat(request.getLocationLat());
    profile.setLocationLng(request.getLocationLng());
    profile.setLogoUrl(request.getLogoUrl());
    return partnerRepository.save(profile);
  }

  public List<PartnerProfile> list() {
    return partnerRepository.findAll();
  }

  public PartnerProfile getById(UUID id) {
    return partnerRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Partner not found"));
  }

  public PartnerProduct addProduct(PartnerProfile partner, PartnerProductRequest request) {
    PartnerProduct product = new PartnerProduct();
    product.setPartner(partner);
    product.setName(request.getName());
    product.setPrice(request.getPrice());
    product.setImageUrl(request.getImageUrl());
    return productRepository.save(product);
  }

  public List<PartnerProduct> listProducts(PartnerProfile partner) {
    return productRepository.findByPartner(partner);
  }
}
