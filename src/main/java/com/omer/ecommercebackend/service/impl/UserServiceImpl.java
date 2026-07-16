package com.omer.ecommercebackend.service.impl;


import com.omer.ecommercebackend.dto.LoginDTO;
import com.omer.ecommercebackend.dto.UserDTO;
import com.omer.ecommercebackend.entity.User;
import com.omer.ecommercebackend.repository.UserRepository;
import com.omer.ecommercebackend.security.JwtService;
import com.omer.ecommercebackend.service.UserService;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class UserServiceImpl implements UserService {


    @Autowired
    private UserRepository userRepository;


    @Autowired
    private ModelMapper modelMapper;


    @Autowired
    private PasswordEncoder passwordEncoder;


    @Autowired
    private JwtService jwtService;



    @Override
    public UserDTO registerUser(UserDTO userDTO) {


        if(userRepository.findByEmail(userDTO.getEmail()).isPresent()) {

            throw new RuntimeException("Email already exists");

        }


        User user = modelMapper.map(userDTO, User.class);


        user.setPassword(
                passwordEncoder.encode(userDTO.getPassword())
        );


        user.setRole("USER");


        User savedUser = userRepository.save(user);


        return modelMapper.map(savedUser, UserDTO.class);

    }



    @Override
    public String loginUser(LoginDTO loginDTO) {


        User user = userRepository.findByEmail(loginDTO.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );



        if(!passwordEncoder.matches(
                loginDTO.getPassword(),
                user.getPassword()
        )) {

            throw new RuntimeException("Invalid password");

        }



        return jwtService.generateToken(user.getEmail());

    }

}