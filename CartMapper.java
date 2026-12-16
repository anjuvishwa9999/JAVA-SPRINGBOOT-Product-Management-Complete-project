package com.example.productmanagement.mapper;

import com.example.productmanagement.dto.cartDto;
import com.example.productmanagement.entity.Cart;

public class CartMapper {

    public static cartDto mapToCartDto(Cart cart){
        cartDto cartDto = new cartDto();
        cartDto.setCartId(cart.getCartId());
        cartDto.setCartCount(cart.getCartCount());
        return cartDto;

    }

    public static Cart mapToCart(cartDto cartDto){
        Cart cart = new Cart();
        cart.setCartId(cartDto.getCartId());
        cart.setCartCount(cartDto.getCartCount());
        return cart;
    }

}
