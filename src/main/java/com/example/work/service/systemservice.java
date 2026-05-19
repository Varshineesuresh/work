package com.example.work.service;

import org.springframework.stereotype.Service;
import com.example.work.repository.systemrepository;
import com.example.work.entity.system;
import java.util.List;
import java.util.Optional;

@Service
public class systemservice {

	private final systemrepository repo;

	public systemservice(systemrepository repo) {
		this.repo = repo;
	}

	public List<system> findAll() {
		return repo.findAll();
	}

	public Optional<system> findById(Long id) {
		return repo.findById(id);
	}

	public Optional<system> findBySystemName(String name) {
		return repo.findBySystemName(name);
	}

	public system save(system s) {
		return repo.save(s);
	}

	public void deleteById(Long id) {
		repo.deleteById(id);
	}
}
