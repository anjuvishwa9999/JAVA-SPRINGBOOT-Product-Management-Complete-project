package com.example.productmanagement.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import com.example.productmanagement.entity.Orders;

@Component
public interface ordersRepo extends JpaRepository<Orders,Long>{

    List<Orders> findByUserId(Long userId);

    Optional<Orders> findByIdAndUserId( Long orderId,Long userId);

}
