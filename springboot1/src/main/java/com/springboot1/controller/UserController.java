package com.springboot1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.springboot1.exception.InvalidInputException;
import com.springboot1.exception.NotFoundException;
import com.springboot1.model.User;
import com.springboot1.service.UserService;

@CrossOrigin(origins = "*")
@RestController
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping("/add")
	public User registerUser(@RequestBody User user) {

		if (user.getName() == null || user.getName().trim().isEmpty())
			throw new InvalidInputException("Name is required");

		if (user.getEmail() == null || user.getEmail().trim().isEmpty())
			throw new InvalidInputException("Email is required");

		if (user.getPhoneNumber() == null || user.getPhoneNumber().trim().isEmpty())
			throw new InvalidInputException("Phone number is required");

		if (user.getPassword() == null || user.getPassword().trim().isEmpty())
			throw new InvalidInputException("Password is required");

		return userService.registerUser(user);
	}

	@GetMapping("/get-all-user")
	public List<User> getAllUser() {
		return userService.getAllUser();
	}

	@GetMapping("/get-user-by-id/{id}")
	public User getById(@PathVariable int id) {
		return userService.getById(id);
	}

	@DeleteMapping("/delete-user/{id}")
	public String deleteById(@PathVariable int id) {
		userService.deleteById(id);
		return "User deleted successfully";
	}
	
	@PostMapping("/login")
	public String login(String email, String password) {
		if(!userService.userExist(email)) throw new NotFoundException("User does not exist");
		if(!userService.checkPassword(email,password)) throw new NotFoundException("Invalid Password");
		return "login successful";
	}
}