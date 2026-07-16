package com.omer.ecommercebackend.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class UserDTO {


    private Long id;


    @NotBlank(message = "Name is required")
    private String name;


    @NotBlank(message = "Email is required")
    @Email(message = "Enter valid email")
    private String email;


    @NotBlank(message = "Password is required")
    private String password;


    private String role;

}