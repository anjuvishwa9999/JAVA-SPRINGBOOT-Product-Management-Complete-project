package com.example.productmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class productsDto {

    private Long productId;

    @NotBlank(message = "Product name is required")
    private String productName;
}
