package com.TaskmanagementSystem.DTO;



import com.TaskmanagementSystem.Enum.Role;
import com.TaskmanagementSystem.DTO.RegisterRequestDTO;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegisterRequestDTO {
	
	public String userName;
	public String userOfficialEmail;
	public String password;
	public String register;
	public Role role;
}
