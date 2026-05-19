package com.example.work.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.work.entity.user;
import java.util.Optional;

public interface userrepository extends JpaRepository<user, Long> {
	Optional<user> findByUsername(String username);
	boolean existsByUsername(String username);
}
