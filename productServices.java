package com.example.productmanagement.service;

import org.springframework.stereotype.Service;

import com.example.productmanagement.dto.productsDto;
import com.example.productmanagement.entity.Products;
import com.example.productmanagement.mapper.ProductMapper;
import com.example.productmanagement.repository.productRepo;

@Service
public class productServices {

    private productRepo productRepo;
    public productServices(productRepo productRepo){
        this.productRepo=productRepo;
    }

    public productsDto addProduct(productsDto productsDto){
        Products saveProducts = ProductMapper.mapToProduct(productsDto);
        Products saved = productRepo.save(saveProducts);
       
        return ProductMapper.mapToProductDto(saved);

        
    }

    
}
