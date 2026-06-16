package com.rasenflix.backend.service;


import java.util.Optional;

import org.springframework.stereotype.Service;

import com.rasenflix.backend.model.User;
import com.rasenflix.backend.repository.UserRepository;

@Service
public class UserService {

	
	private final UserRepository userRepository;
	
	public UserService(UserRepository userRepo) {
		this.userRepository = userRepo;
	}


	public User saveUser(User user) {
		return userRepository.save(user);
	}
	
	
	public Optional<User> findByEmail(String email) {
		return userRepository.findByEmail(email);
	}
	
	public boolean emailExist(String email) {
		return userRepository.existsByEmail(email);
	}
	
}
