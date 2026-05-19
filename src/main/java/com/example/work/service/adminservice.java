package com.example.work.service;

import org.springframework.stereotype.Service;
import com.example.work.repository.adminrepository;
import com.example.work.entity.admin;
import java.util.List;
import java.util.Optional;

@Service
public class adminservice {

	private final adminrepository repo;

	public adminservice(adminrepository repo) {
		this.repo = repo;
	}

	public List<admin> findAll() {
		return repo.findAll();
	}

	public Optional<admin> findById(Long id) {
		return repo.findById(id);
	}

	public Optional<admin> findByName(String name) {
		return repo.findByName(name);
	}

	public admin save(admin a) {
		return repo.save(a);
	}

	public void deleteById(Long id) {
		repo.deleteById(id);
	}
}
