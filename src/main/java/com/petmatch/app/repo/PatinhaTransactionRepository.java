package com.petmatch.app.repo;

import com.petmatch.app.domain.PatinhaTransaction;
import com.petmatch.app.domain.User;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatinhaTransactionRepository extends JpaRepository<PatinhaTransaction, UUID> {
  List<PatinhaTransaction> findByUserOrderByCreatedAtDesc(User user);
}
