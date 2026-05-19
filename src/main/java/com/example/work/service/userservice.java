package com.example.work.service;

import org.springframework.stereotype.Service;
import com.example.work.repository.userrepository;
import com.example.work.entity.user;
import java.util.List;
import java.util.Optional;

@Service
public class userservice {

	private final userrepository repo;

	public userservice(userrepository repo) {
		this.repo = repo;
	}

	public List<user> findAll() {
		return repo.findAll();
	}

	public Optional<user> findById(Long id) {
		return repo.findById(id);
	}

	public Optional<user> findByUsername(String username) {
		return repo.findByUsername(username);
	}

	public user save(user u) {
		return repo.save(u);
	}

	public void deleteById(Long id) {
		repo.deleteById(id);
	}
}
