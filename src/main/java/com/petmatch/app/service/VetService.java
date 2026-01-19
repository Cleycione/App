package com.petmatch.app.service;

import com.petmatch.app.domain.User;
import com.petmatch.app.domain.VetClinicProfile;
import com.petmatch.app.dto.VetClinicProfileRequest;
import com.petmatch.app.repo.VetClinicProfileRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class VetService {
  private final VetClinicProfileRepository repository;

  public VetService(VetClinicProfileRepository repository) {
    this.repository = repository;
  }

  public VetClinicProfile create(User user, VetClinicProfileRequest request) {
    VetClinicProfile profile = new VetClinicProfile();
    profile.setUser(user);
    profile.setClinicName(request.getClinicName());
    if (request.getSpecialties() != null) {
      profile.setSpecialties(request.getSpecialties());
    }
    profile.setLocationLat(request.getLocationLat());
    profile.setLocationLng(request.getLocationLng());
    if (request.getPhotos() != null) {
      profile.setPhotos(request.getPhotos());
    }
    return repository.save(profile);
  }

  public List<VetClinicProfile> list() {
    return repository.findAll();
  }

  public VetClinicProfile getById(UUID id) {
    return repository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Vet clinic not found"));
  }
}
