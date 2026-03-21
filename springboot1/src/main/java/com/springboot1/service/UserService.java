package com.springboot1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot1.exception.NotFoundException;
import com.springboot1.model.User;
import com.springboot1.repo.UserRepo;

@Service
public class UserService {

	@Autowired
	private UserRepo userRepo;

	public User registerUser(User user) {
		return userRepo.save(user);
	}

	public List<User> getAllUser() {
		return userRepo.findAll();
	}

	public User getById(int id) {
		return userRepo.findById(id)
				.orElseThrow(() -> new NotFoundException("User not found with id " + id));
	}

	public void deleteById(int id) {
		if (!userRepo.existsById(id)) {
			throw new NotFoundException("User not found with id " + id);
		}
		userRepo.deleteById(id);
	}

	public boolean userExist(String email) {
		return userRepo.existsByEmail(email);
	}

	public boolean checkPassword(String email, String password) {
		User user = userRepo.findByEmail(email)
				.orElseThrow(() -> new NotFoundException("User not found with email " + email));

		return user.getPassword().equals(password);
	}
}