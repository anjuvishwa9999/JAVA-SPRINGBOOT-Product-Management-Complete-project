package com.example.productmanagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import com.example.productmanagement.entity.Cart;

@Component
public interface cartRepo extends JpaRepository<Cart,Long> {

    Optional<Cart> findByUserId(Long userId);

}
