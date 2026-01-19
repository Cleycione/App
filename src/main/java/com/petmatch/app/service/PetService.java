package com.petmatch.app.service;

import com.petmatch.app.domain.Pet;
import com.petmatch.app.domain.PetHealthRecord;
import com.petmatch.app.domain.User;
import com.petmatch.app.dto.CreateHealthRecordRequest;
import com.petmatch.app.dto.CreatePetRequest;
import com.petmatch.app.repo.PetHealthRecordRepository;
import com.petmatch.app.repo.PetRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class PetService {
  private final PetRepository petRepository;
  private final PetHealthRecordRepository healthRecordRepository;

  public PetService(PetRepository petRepository, PetHealthRecordRepository healthRecordRepository) {
    this.petRepository = petRepository;
    this.healthRecordRepository = healthRecordRepository;
  }

  public Pet create(User owner, CreatePetRequest request) {
    Pet pet = new Pet();
    pet.setOwner(owner);
    pet.setName(request.getName());
    pet.setSpecies(request.getSpecies());
    pet.setBreed(request.getBreed());
    pet.setGender(request.getGender());
    pet.setAge(request.getAge());
    pet.setPhotoUrl(request.getPhotoUrl());
    return petRepository.save(pet);
  }

  public List<Pet> list(User owner) {
    return petRepository.findByOwner(owner);
  }

  public Pet getById(UUID id) {
    return petRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Pet not found"));
  }

  public PetHealthRecord addHealthRecord(Pet pet, CreateHealthRecordRequest request) {
    PetHealthRecord record = new PetHealthRecord();
    record.setPet(pet);
    record.setType(request.getType());
    record.setTitle(request.getTitle());
    record.setDetails(request.getDetails());
    record.setEventDate(request.getEventDate());
    record.setAttachmentUrl(request.getAttachmentUrl());
    return healthRecordRepository.save(record);
  }

  public List<PetHealthRecord> listHealthRecords(Pet pet) {
    return healthRecordRepository.findByPet(pet);
  }
}
