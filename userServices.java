package com.example.productmanagement.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.productmanagement.dto.userDto;
import com.example.productmanagement.entity.User;
import com.example.productmanagement.exception.ResourceNotFoundException;
import com.example.productmanagement.mapper.UserMapper;
import com.example.productmanagement.repository.userRepo;

@Service
public class userServices {

    private userRepo userRepo;
    public userServices(userRepo userRepo){
        this.userRepo=userRepo;
    }

    public userDto createUser(userDto userDto){
    
      User user = UserMapper.mapToUser(userDto);
      User addedUser = userRepo.save(user);
      return UserMapper.mapToUserDto(addedUser);

    }

    public List<userDto> getAllUser(){
        
        List<User> getAll = userRepo.findAll();
        return getAll.stream().map((user)->UserMapper.mapToUserDto(user)).collect(Collectors.toList());
        


    }

    public userDto findOneUser(Long id){
       
        User findOne= userRepo.findById(id).
        orElseThrow(()-> new ResourceNotFoundException("Not able to find the user"+id));
        return UserMapper.mapToUserDto(findOne);

    }

    public Boolean deleteOneUser(Long id){
        User findOne = userRepo.findById(id).
        orElseThrow(()-> new ResourceNotFoundException("Not able to find the user"+id));
        if(findOne == null){
            return false;

        }else{
            userRepo.deleteById(id);
        }
        return true;
    }

    public userDto updateUser(Long id,userDto userDto){
        User findOne = userRepo.findById(id).
        orElseThrow(()-> new ResourceNotFoundException("Not able to find the user"+id));
        if(findOne != null){
            findOne.setName(userDto.getName());
            findOne.setEmail(userDto.getEmail());
            findOne.setAddress(userDto.getAddress());

        }
        return UserMapper.mapToUserDto(findOne);

    }

    

}
