package com.example.productmanagement.mapper;

import com.example.productmanagement.dto.userDto;
import com.example.productmanagement.entity.User;

public class UserMapper {

    public static userDto mapToUserDto(User User){
        

            userDto user = new userDto();
            user.setId(User.getId());
            user.setName(User.getName());
            user.setEmail(User.getEmail());
            user.setAddress(User.getAddress());

            return user;

      
        
    }
    public static User mapToUser(userDto userDto){
        User user = new User();
        user.setId(userDto.getId());
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setAddress(userDto.getAddress());

        return user;
    }


}
