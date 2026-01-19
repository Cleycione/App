package com.petmatch.app.service;

import com.petmatch.app.domain.CaregiverProfile;
import com.petmatch.app.domain.User;
import com.petmatch.app.dto.CaregiverProfileRequest;
import com.petmatch.app.repo.CaregiverProfileRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class CaregiverService {
  private final CaregiverProfileRepository repository;

  public CaregiverService(CaregiverProfileRepository repository) {
    this.repository = repository;
  }

  public CaregiverProfile create(User user, CaregiverProfileRequest request) {
    CaregiverProfile profile = new CaregiverProfile();
    profile.setUser(user);
    profile.setBio(request.getBio());
    profile.setRatePerDay(request.getRatePerDay());
    profile.setLocationLat(request.getLocationLat());
    profile.setLocationLng(request.getLocationLng());
    if (request.getPhotos() != null) {
      profile.setPhotos(request.getPhotos());
    }
    return repository.save(profile);
  }

  public List<CaregiverProfile> list() {
    return repository.findAll();
  }

  public CaregiverProfile getById(UUID id) {
    return repository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Caregiver not found"));
  }
}
