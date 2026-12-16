package com.example.productmanagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import com.example.productmanagement.entity.Roles;

@Component
public interface roleRepo extends JpaRepository<Roles,Long>{
    Optional<Roles> findByName(Roles roleName);

}
