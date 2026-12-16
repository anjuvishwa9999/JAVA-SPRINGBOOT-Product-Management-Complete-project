package com.example.productmanagement.dto;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor

public class cartDto {

    private Long cartId;
    @Size (min=0, max=10)
    private Integer cartCount;


}
