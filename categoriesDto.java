package com.example.productmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class categoriesDto {


    private Long categoriesId;
    
    @NotBlank(message = "categories name is required")
    private String categoriesName;
}
