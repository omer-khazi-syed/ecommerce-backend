package com.omer.ecommercebackend.controller;


import com.omer.ecommercebackend.dto.LoginDTO;
import com.omer.ecommercebackend.dto.UserDTO;
import com.omer.ecommercebackend.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/users")
public class UserController {


    @Autowired
    private UserService userService;



    // Register API
    @PostMapping("/register")
    public ResponseEntity<UserDTO> registerUser(
            @RequestBody UserDTO userDTO
    ){

        UserDTO savedUser = userService.registerUser(userDTO);

        return ResponseEntity.ok(savedUser);
    }



    // Login API
    @PostMapping("/login")
    public ResponseEntity<String> loginUser(
            @RequestBody LoginDTO loginDTO
    ){

        String token = userService.loginUser(loginDTO);

        return ResponseEntity.ok(token);
    }


}