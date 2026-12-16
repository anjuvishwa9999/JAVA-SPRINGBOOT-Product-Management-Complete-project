package com.example.productmanagement.mapper;

import com.example.productmanagement.dto.inventoryDto;
import com.example.productmanagement.entity.Inventory;

public class InventoryMapper {

    public static inventoryDto mapToInventoryDto(Inventory inventory){
        inventoryDto inventoryDto = new inventoryDto();
        inventoryDto.setInventoryId(inventory.getInventoryId());
        inventoryDto.setCount(inventory.getCount());
        return inventoryDto;
    }

    public static Inventory mapToInventory(inventoryDto inventoryDto){
        Inventory inventory = new Inventory();
        inventory.setInventoryId(inventoryDto.getInventoryId());
        inventory.setCount(inventoryDto.getCount());
        return inventory;
    }

}
