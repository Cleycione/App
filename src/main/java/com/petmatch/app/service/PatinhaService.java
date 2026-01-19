package com.petmatch.app.service;

import com.petmatch.app.domain.PatinhaTransaction;
import com.petmatch.app.domain.PatinhaType;
import com.petmatch.app.domain.User;
import com.petmatch.app.repo.PatinhaTransactionRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PatinhaService {
  private final PatinhaTransactionRepository repository;
  private final com.petmatch.app.repo.UserRepository userRepository;

  public PatinhaService(PatinhaTransactionRepository repository,
                        com.petmatch.app.repo.UserRepository userRepository) {
    this.repository = repository;
    this.userRepository = userRepository;
  }

  public PatinhaTransaction earn(User user, int amount, String description) {
    PatinhaTransaction tx = new PatinhaTransaction();
    tx.setUser(user);
    tx.setType(PatinhaType.EARN);
    tx.setAmount(amount);
    tx.setDescription(description);
    user.setPoints(user.getPoints() + amount);
    userRepository.save(user);
    return repository.save(tx);
  }

  public PatinhaTransaction redeem(User user, int amount, String description) {
    if (user.getPoints() < amount) {
      throw new IllegalArgumentException("Not enough points");
    }
    PatinhaTransaction tx = new PatinhaTransaction();
    tx.setUser(user);
    tx.setType(PatinhaType.REDEEM);
    tx.setAmount(amount);
    tx.setDescription(description);
    user.setPoints(user.getPoints() - amount);
    userRepository.save(user);
    return repository.save(tx);
  }

  public List<PatinhaTransaction> list(User user) {
    return repository.findByUserOrderByCreatedAtDesc(user);
  }
}
