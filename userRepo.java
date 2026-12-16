package com.example.productmanagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import com.example.productmanagement.entity.User;

@Component
public interface userRepo extends  JpaRepository<User,Long>{
    Optional<User> findByName(String name);

    boolean existsByName(String name);
}
