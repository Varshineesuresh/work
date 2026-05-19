package com.example.work.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.work.entity.system;
import java.util.Optional;

public interface systemrepository extends JpaRepository<system, Long> {
	Optional<system> findBySystemName(String systemName);
}
