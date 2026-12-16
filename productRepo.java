package com.example.productmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import com.example.productmanagement.entity.Products;

@Component
public interface productRepo extends JpaRepository<Products,Long> {

}
