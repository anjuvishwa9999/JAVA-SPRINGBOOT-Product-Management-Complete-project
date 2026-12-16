package com.example.productmanagement.dto;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor

public class inventoryDto {
    private Long inventoryId;
    
    @Size(min=2, max=10)
    private Integer count;
}
