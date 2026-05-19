package com.example.work.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.work.entity.file;
import java.util.List;
import java.util.Optional;

public interface filerepository extends JpaRepository<file, Long> {
	Optional<file> findByFilename(String filename);
	List<file> findByFilenameContainingIgnoreCase(String term);
}
