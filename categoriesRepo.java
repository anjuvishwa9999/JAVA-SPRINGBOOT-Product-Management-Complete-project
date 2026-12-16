package com.example.productmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import com.example.productmanagement.entity.Categories;

@Component
public interface categoriesRepo extends JpaRepository<Categories,Long>{

}
