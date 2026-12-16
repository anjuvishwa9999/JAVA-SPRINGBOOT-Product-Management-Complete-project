package com.example.productmanagement.controller;

import java.util.List;

import org.springframework.data.domain.jaxb.SpringDataJaxb.OrderDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.productmanagement.dto.ordersDto;
import com.example.productmanagement.service.orderServices;

@RestController
@RequestMapping("/api/orders")
public class orderController {

    private orderServices orderServices;
    public orderController(orderServices orderServices){
        this.orderServices=orderServices;
    }

    @PostMapping
    public ResponseEntity<OrderDto> placeOrder(Authentication authentication) {

        String email = authentication.getName();
        OrderDto placedOrder =orderServices.toPlaceOrder(email);

        return ResponseEntity.status(HttpStatus.CREATED).body(placedOrder);
    }

    @GetMapping("/user-orders")
    public ResponseEntity<List<OrderDto>> getUserOrders(Authentication authentication) {

    return ResponseEntity.ok(orderService.getUserOrders(authentication.getName())
    );
}

    @GetMapping("/{id}")
    public ResponseEntity<OrderDto> getOrder(@PathVariable Long id,Authentication authentication) {

    return ResponseEntity.ok(orderService.getOrderById(id,authentication.getName()));
    
    }

}
