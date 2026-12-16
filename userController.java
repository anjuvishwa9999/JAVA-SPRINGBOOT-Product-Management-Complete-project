package com.example.productmanagement.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.productmanagement.dto.userDto;
import com.example.productmanagement.service.userServices;

@RestController
@RequestMapping("/api/user")
public class userController {

    private userServices userServices;

    public userController(userServices userServices){
        this.userServices=userServices;
    }

    @PostMapping
    public ResponseEntity<userDto> addUser(@RequestBody userDto userDto){
        userDto addUser =userServices.createUser(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(addUser);
    }

    @GetMapping
    public ResponseEntity<List<userDto>> getAllUser(){
        List<userDto> allUsers =userServices.getAllUser();
        return ResponseEntity.status(HttpStatus.OK).body(allUsers);
    }

    @GetMapping("{id}")
    public ResponseEntity<userDto> getOneUser(@PathVariable Long id){
       userDto oneUser= userServices.findOneUser(id);
       return ResponseEntity.status(HttpStatus.OK).body(oneUser);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Boolean> deleteOneUser(@PathVariable Long id){
        Boolean  deleteOne = userServices.deleteOneUser(id);
        return ResponseEntity.ok(deleteOne);
    }

    @PutMapping("{id}")
    public ResponseEntity<userDto> updateUser(@PathVariable Long id, @RequestBody userDto userDto){
      userDto updatedUser =   userServices.updateUser(id,userDto);
      return ResponseEntity.status(HttpStatus.OK).body(updatedUser);
    }





}
