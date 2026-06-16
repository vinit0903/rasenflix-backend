package com.rasenflix.backend.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="users")
public class User {


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private String userName;
	
	@Column(nullable = false)
	private String email;
	
	@Column(nullable = false)
	private String password;
	
	@CreationTimestamp
	@Column(nullable = false , updatable = false)
	private LocalDateTime createdAt;
	
	private String profileImage;
	
	@Builder.Default
	@Column(nullable = false)
	private Integer xpPoints=0;
	
	@Builder.Default
	@Column(nullable = false)
	private Integer streakDays=0;
	
	@Builder.Default
	@Column(nullable = false)
	private Integer currentLevel=1;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Role role;
	
	
}
