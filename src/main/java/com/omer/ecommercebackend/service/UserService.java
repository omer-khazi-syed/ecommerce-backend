package com.omer.ecommercebackend.service;

import com.omer.ecommercebackend.dto.LoginDTO;
import com.omer.ecommercebackend.dto.UserDTO;

public interface UserService {

    UserDTO registerUser(UserDTO userDTO);

    String loginUser(LoginDTO loginDTO);

}