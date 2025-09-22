package com.example.usermanagement;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserInfo , Long> {
    Optional<UserInfo > findByEmail(String email);
    Optional<UserInfo > findById(Long id);
    Optional<UserInfo> findByEmailAndPassword(String email, String password);
	UserInfo findByname(String name);
}
