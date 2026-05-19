package com.example.work.service;

import org.springframework.stereotype.Service;
import com.example.work.repository.filerepository;
import com.example.work.entity.file;
import java.util.List;
import java.util.Optional;

@Service
public class fileservice {

	private final filerepository repo;

	public fileservice(filerepository repo) {
		this.repo = repo;
	}

	public List<file> findAll() {
		return repo.findAll();
	}

	public Optional<file> findById(Long id) {
		return repo.findById(id);
	}

	public Optional<file> findByFilename(String filename) {
		return repo.findByFilename(filename);
	}

	public file save(file f) {
		return repo.save(f);
	}

	public void deleteById(Long id) {
		repo.deleteById(id);
	}
}
