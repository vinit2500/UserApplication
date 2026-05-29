package com.user.controllers;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.entities.User;
import com.user.services.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	
	@Value("${test.environment.variable}")
	private String testEnvironmentVariable;

	@Value("${test.email}")
	private String testEmail;

	@Autowired
	UserService userService;
	
	
    private static final Logger log = LoggerFactory.getLogger(UserController.class);


	// create
	@PostMapping
	ResponseEntity<User> createUser(@RequestBody User user) {
		User u = userService.createUser(user);
		return new ResponseEntity<>(u, HttpStatus.CREATED);
	}

	// update
	@PutMapping("/{userId}")
	ResponseEntity<User> updateUser(@RequestBody User user, @PathVariable("userId") String userId) {
		User user1 = userService.updateUser(userId, user);
		return new ResponseEntity<>(user1, HttpStatus.OK);
	}

	// delete
	@DeleteMapping("/{userId}")
	ResponseEntity<String> deleteUser(@PathVariable String userId) {
		userService.deleteUser(userId);
		return new ResponseEntity<>("User is deleted", HttpStatus.OK);
	}

	// get all users
	@GetMapping
	ResponseEntity<List<User>> getAllUsers() {
		
		log.info("TEST_ENVIRONMENT_VARIABLE: {}", testEnvironmentVariable);
        log.info("TEST_EMAIL: {}", testEmail);
		List<User> allUsers = userService.getAllUsers();
		return new ResponseEntity<>(allUsers, HttpStatus.OK);
	}

	// get single user by id
	@GetMapping("single/{userId}")
	ResponseEntity<User> getSingleUserById(@PathVariable String userId) {
		return new ResponseEntity<>(userService.getSingleUserById(userId), HttpStatus.OK);
	}

	// get single user by email
	@GetMapping("email/{userEmail}")
	ResponseEntity<User> getSingleUserByEmail(@PathVariable String userEmail) {
		return new ResponseEntity<>(userService.getSingleUserByEmail(userEmail), HttpStatus.OK);
	}

	// search user
	@GetMapping("search/{keywords}")
	ResponseEntity<List<User>> getUserByKeyword(@PathVariable String keywords) {
		return new ResponseEntity<>(userService.searchUser(keywords), HttpStatus.OK);
	}
}
