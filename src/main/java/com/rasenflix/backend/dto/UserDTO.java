package com.rasenflix.backend.dto;

import java.time.LocalDateTime;
import com.rasenflix.backend.model.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {
		private Long id;
    private String userName;
    private String email;
    private Role role;
    private String profileImage;
    private Integer xpPoints;
    private Integer streakDays;
    private Integer currentLevel;
    private LocalDateTime createdAt;
	
	
		


	

}
