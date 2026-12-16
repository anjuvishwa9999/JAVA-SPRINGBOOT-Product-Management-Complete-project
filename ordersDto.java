package com.example.productmanagement.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class ordersDto {
    private Long orderId;

    @NotBlank(message = "Order name is required")
    private String orderName;
    private Integer orderItem;
    private List<orderItemDto> item;


}
