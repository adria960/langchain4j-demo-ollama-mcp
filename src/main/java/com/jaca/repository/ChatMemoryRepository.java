package com.jaca.repository;

import com.jaca.model.ChatMemoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatMemoryRepository extends JpaRepository<ChatMemoryEntity, String> {
}
