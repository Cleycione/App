package com.petmatch.app.controller;

import com.petmatch.app.domain.Pet;
import com.petmatch.app.domain.PetHealthRecord;
import com.petmatch.app.domain.User;
import com.petmatch.app.dto.CreateHealthRecordRequest;
import com.petmatch.app.dto.CreatePetRequest;
import com.petmatch.app.dto.PetResponse;
import com.petmatch.app.service.CurrentUserService;
import com.petmatch.app.service.PetService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pets")
public class PetController {
  private final PetService petService;
  private final CurrentUserService currentUserService;

  public PetController(PetService petService, CurrentUserService currentUserService) {
    this.petService = petService;
    this.currentUserService = currentUserService;
  }

  @PostMapping
  public ResponseEntity<PetResponse> create(@Valid @RequestBody CreatePetRequest request) {
    User user = currentUserService.getCurrentUser();
    Pet pet = petService.create(user, request);
    return ResponseEntity.ok(toResponse(pet));
  }

  @GetMapping
  public ResponseEntity<List<PetResponse>> list() {
    User user = currentUserService.getCurrentUser();
    List<PetResponse> pets = petService.list(user).stream()
      .map(this::toResponse)
      .collect(Collectors.toList());
    return ResponseEntity.ok(pets);
  }

  @GetMapping("/{id}")
  public ResponseEntity<PetResponse> get(@PathVariable UUID id) {
    return ResponseEntity.ok(toResponse(petService.getById(id)));
  }

  @PostMapping("/{id}/health-records")
  public ResponseEntity<PetHealthRecord> addHealthRecord(@PathVariable UUID id,
                                                         @RequestBody CreateHealthRecordRequest request) {
    Pet pet = petService.getById(id);
    return ResponseEntity.ok(petService.addHealthRecord(pet, request));
  }

  @GetMapping("/{id}/health-records")
  public ResponseEntity<List<PetHealthRecord>> listHealthRecords(@PathVariable UUID id) {
    Pet pet = petService.getById(id);
    return ResponseEntity.ok(petService.listHealthRecords(pet));
  }

  private PetResponse toResponse(Pet pet) {
    return new PetResponse(pet.getId(), pet.getName(), pet.getSpecies(), pet.getBreed(),
      pet.getGender(), pet.getAge(), pet.getPhotoUrl(), pet.getCreatedAt());
  }
}
