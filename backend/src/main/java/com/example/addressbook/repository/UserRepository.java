package com.example.addressbook.repository;

import com.example.addressbook.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Spring Data JPA 会自动根据方法名创建查询
    // "findByUsername" -> "SELECT * FROM users WHERE username = ?"
    Optional<User> findByUsername(String username);
}