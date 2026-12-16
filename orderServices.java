package com.example.productmanagement.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.jaxb.SpringDataJaxb.OrderDto;
import org.springframework.stereotype.Service;

import com.example.productmanagement.dto.ordersDto;
import com.example.productmanagement.entity.Cart;
import com.example.productmanagement.entity.Cart_Item;
import com.example.productmanagement.entity.Inventory;
import com.example.productmanagement.entity.Order_Item;
import com.example.productmanagement.entity.Orders;
import com.example.productmanagement.entity.User;
import com.example.productmanagement.exception.ResourceNotFoundException;
import com.example.productmanagement.mapper.CartMapper;
import com.example.productmanagement.mapper.OrderMapper;
import com.example.productmanagement.repository.cartRepo;
import com.example.productmanagement.repository.inventoryRepo;
import com.example.productmanagement.repository.ordersRepo;
import com.example.productmanagement.repository.userRepo;

import jakarta.transaction.Transactional;

@Service
public class orderServices {

   
    private  userRepo userRepo;
    public orderServices(userRepo userRepo){
        this.userRepo=userRepo;
    }

    private  cartRepo cartRepo;
    public orderServices(cartRepo cartRepo){
        this.cartRepo= cartRepo;
    }
   
    private  inventoryRepo inventoryRepo;
    public orderServices(inventoryRepo inventoryRepo){
        this.inventoryRepo=inventoryRepo;
    }

     private ordersRepo ordersRepo;
    public orderServices(ordersRepo ordersRepo){
        this.ordersRepo=ordersRepo;
    }
    

    @Transactional
    public ordersDto toplaceOrder(String name) {

        
        User user = userRepo.findByName(name).orElseThrow(() -> new ResourceNotFoundException("User not able to find"));

        Cart cart = cartRepo.findByUserId(user.getId()).orElseThrow(() ->new ResourceNotFoundException("Cart not present"));
                    
        if (cart.getCartCount() == null) {
            throw new ResourceNotFoundException("Cart is empty");
        }

        Orders order = new Orders();
        order.setUser(user);

        List<Order_Item> orderItems = new ArrayList<>();

        for (Cart_Item cartItem : orderItems.getOrderName()) {

            Long productId = cartItem.getCartItemId();
            Integer quantity = cartItem.getCartItem();
            Inventory inventory =inventoryRepo .findByProductIdForUpdate(productId).
            orElseThrow(() -> new ResourceNotFoundException("Not able to find the product"));

            if (inventory.getCount() < quantity) {
                throw new ResourceNotFoundException("Insufficient stock for product: "+ productId);
            }
            
        Order_Item item = new Order_Item();
        item.setOrderName(name);
        orderItems.add(item);
        inventory.setCount(inventory.getCount() - quantity);
        inventoryRepo.save(inventory);
        }

         Orders savedOrder = ordersRepo.save(order);
         cartRepo.save(cart);
         return OrderMapper.mapToOrderDto(savedOrder);
    }

    public List<OrderDto> getUserOrders(String name) {

    User user = userRepo.findByName(name).orElseThrow(() ->new ResourceNotFoundException("User not found"));

    return ordersRepo.findByUserId(user.getId()).stream().map(OrderMapper.mapToOrderDto(user)).toList();

    }

    public OrderDto getOrderById( Long orderId, String name) {

    User user = userRepo.findByName(name).orElseThrow(() -> new ResourceNotFoundException("User not able to find"));

    Orders order = ordersRepo.findByIdAndUserId(orderId, user.getId()).orElseThrow(() ->new ResourceNotFoundException("Order not found"));

    return OrderMapper.mapToOrderDto(order);

 }

}
