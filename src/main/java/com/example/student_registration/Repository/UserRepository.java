package com.example.student_registration.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.student_registration.Entity.User;

public interface UserRepository  extends JpaRepository<User, Long>{

	Optional<User> findByVerificationToken(String verificationToken);

	Optional<User> findByEmail(String email);
	
}
