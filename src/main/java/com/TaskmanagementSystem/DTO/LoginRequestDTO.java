package com.TaskmanagementSystem.DTO;

import lombok.*;
import com.TaskmanagementSystem.DTO.LoginRequestDTO;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginRequestDTO {
	
	public String userOfficialEmail;
	public String password;

}