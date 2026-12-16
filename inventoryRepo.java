package com.example.productmanagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Component;

import com.example.productmanagement.entity.Inventory;

import jakarta.persistence.LockModeType;

@Component
public interface inventoryRepo extends JpaRepository<Inventory,Long>{

     @Lock(LockModeType.PESSIMISTIC_WRITE)
     @Query("""
        SELECT i FROM Inventory i
        WHERE i.product.id = :productId
    """)

     Optional<Inventory> findByProductIdForUpdate(@Param("productId") Long productId);

}
