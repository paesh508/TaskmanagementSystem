package com.TaskmanagementSystem.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserAuthenticeRepository  extends JpaRepository<com.TaskmanagementSystem.Entity.UserAuthenticate,Long>{
	
	<UserAuthenticate> Optional<UserAuthenticate>findByUserOfficialEmail(String email);


}