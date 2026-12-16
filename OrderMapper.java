package com.example.productmanagement.mapper;

import java.math.BigDecimal;
import java.util.List;

import com.example.productmanagement.dto.orderItemDto;
import com.example.productmanagement.dto.ordersDto;
import com.example.productmanagement.entity.Orders;

public class OrderMapper {

    public static ordersDto mapToOrderDto(Orders orders){
        ordersDto ordersDto= new ordersDto();
        ordersDto.setOrderId(orders.getOrderId());
        ordersDto.setOrderName(orders.getOrderName());
        return ordersDto;
        List<orderItemDto> items =orders.getOrderName().stream().map(item -> {

            orderItemDto newOrder =new orderItemDto();

            newOrder.setProductId(item.getProductId());
            newOrder.setProductName(item.getProductName());
            newOrder.setQuantity(item.getQuantity());

            }).toList();
        return OrderMapper.mapToOrderDto(orders);
        }

    public static Orders mapTOrders(ordersDto ordersDto){
        Orders orders = new Orders();
        orders.setOrderId(ordersDto.getOrderId());
        orders.setOrderName(ordersDto.getOrderName());
        return orders;
    }

}
