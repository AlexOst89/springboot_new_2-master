package com.kata.springboot.springboot_new.dao;

import com.kata.springboot.springboot_new.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
