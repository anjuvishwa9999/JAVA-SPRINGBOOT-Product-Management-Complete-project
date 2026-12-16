package com.example.productmanagement.service;

import org.springframework.stereotype.Service;

import com.example.productmanagement.dto.cartDto;
import com.example.productmanagement.entity.Cart;
import com.example.productmanagement.mapper.CartMapper;
import com.example.productmanagement.repository.cartRepo;

@Service
public class cartServices {

    private  cartRepo cartRepo;
    public cartServices(cartRepo cartRepo){
        this.cartRepo=cartRepo;
    }

    
    public cartDto addToCartProduct(){
        Cart cartElement = CartMapper.mapToCart(null);
        Cart addedElements =cartRepo.save(cartElement);
        if(addedElements != null){
            addedElements.setCartCount(addedElements.getCartCount()+1);
        }
        return CartMapper.mapToCartDto(addedElements);
    }
}
