package com.rasenflix.backend.controller;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rasenflix.backend.dto.UserDTO;
import com.rasenflix.backend.model.User;
import com.rasenflix.backend.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}
	
		@GetMapping("/{id}")
		public ResponseEntity<UserDTO> getUserById(@PathVariable Long id){
			Optional<User> user = userService.findById(id);
			
			if(user.isEmpty()) {
				return ResponseEntity.notFound().build();
			}

			UserDTO userDTO = convertToUserDTO(user.get());
	        return ResponseEntity.ok(userDTO);
			
		}
		
		@PostMapping()
		public ResponseEntity<UserDTO> createUser(@RequestBody User user){
			User savedUser =userService.saveUser(user);
			
			UserDTO userDTO = convertToUserDTO(savedUser);
			
			return ResponseEntity.status(HttpStatus.CREATED).body(userDTO);
		}
	
		private UserDTO convertToUserDTO(User user) {
			UserDTO userDTO = UserDTO.builder()
			        .id(user.getId())
			        .email(user.getEmail())
			        .role(user.getRole())
			        .profileImage(user.getProfileImage())
			        .streakDays(user.getStreakDays())
			        .userName(user.getUserName())
			        .currentLevel(user.getCurrentLevel())
			        .xpPoints(user.getXpPoints())
			        .createdAt(user.getCreatedAt())
			        .build();
			
			return userDTO;
		}

}
