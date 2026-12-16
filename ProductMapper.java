package com.example.productmanagement.mapper;

import com.example.productmanagement.dto.productsDto;
import com.example.productmanagement.entity.Products;

public class ProductMapper {

    public static productsDto mapToProductDto(Products products){
        productsDto productsDto = new productsDto();
        productsDto.setProductId(products.getProductId());
        productsDto.setProductName(products.getProductName());
        return productsDto;
    }

    public static Products mapToProduct(productsDto productsDto){
        Products products = new Products();
        products.setProductId(productsDto.getProductId());
        products.setProductName(productsDto.getProductName());
        return products;
    }

}
