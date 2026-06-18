package com.neobank360.repository;
import com.neobank360.entity.User;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<User, Long>{
	boolean existsByEmail(String Email);
	Optional<User> findByEmail(String email);
	Optional<User> findByAccountNumber(String accountNumber);
	Optional<User> findByUsername(String username);
}

