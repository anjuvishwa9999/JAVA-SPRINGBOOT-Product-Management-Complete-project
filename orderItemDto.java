package com.example.productmanagement.dto;



import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class orderItemDto {

    private Long  orderItemId;
    private String orderName;
    private Integer orderItem;
    
}
