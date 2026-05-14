package com.hirehub.Repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hirehub.Entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	 User findByEmail(String email);
}