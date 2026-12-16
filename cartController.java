package com.example.productmanagement.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.productmanagement.dto.cartDto;
import com.example.productmanagement.service.cartServices;

@RestController
@RequestMapping("/api/cart")
public class cartController {

    private cartServices cartServices;
    public cartController(cartServices cartServices){
        this.cartServices= cartServices;
    }

    @PostMapping
    public ResponseEntity<cartDto> addToCart(){
       cartDto carElements= cartServices.addToCartProduct();
       return ResponseEntity.status(HttpStatus.CREATED).body(carElements);
    }


}
