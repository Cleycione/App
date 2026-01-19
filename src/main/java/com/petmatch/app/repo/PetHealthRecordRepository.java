package com.petmatch.app.repo;

import com.petmatch.app.domain.Pet;
import com.petmatch.app.domain.PetHealthRecord;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetHealthRecordRepository extends JpaRepository<PetHealthRecord, UUID> {
  List<PetHealthRecord> findByPet(Pet pet);
}
