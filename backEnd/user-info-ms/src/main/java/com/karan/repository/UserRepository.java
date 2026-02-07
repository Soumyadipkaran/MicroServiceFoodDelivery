package com.karan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.karan.model.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
