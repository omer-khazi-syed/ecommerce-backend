package com.omer.ecommercebackend.service;

import com.omer.ecommercebackend.dto.CartDTO;

import java.util.List;

public interface CartService {

    CartDTO addToCart(CartDTO cartDTO);

    List<CartDTO> getUserCart(String userEmail);

    void removeFromCart(Long id);
}