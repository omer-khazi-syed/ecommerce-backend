package com.omer.ecommercebackend.service.impl;

import com.omer.ecommercebackend.dto.CartDTO;
import com.omer.ecommercebackend.entity.Cart;
import com.omer.ecommercebackend.exception.ResourceNotFoundException;
import com.omer.ecommercebackend.repository.CartRepository;
import com.omer.ecommercebackend.service.CartService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public CartDTO addToCart(CartDTO cartDTO) {

        Cart cart = modelMapper.map(cartDTO, Cart.class);

        Cart savedCart = cartRepository.save(cart);

        return modelMapper.map(savedCart, CartDTO.class);
    }

    @Override
    public List<CartDTO> getUserCart(String userEmail) {

        return cartRepository.findByUserEmail(userEmail)
                .stream()
                .map(cart -> modelMapper.map(cart, CartDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public void removeFromCart(Long id) {

        Cart cart = cartRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cart item not found"));

        cartRepository.delete(cart);
    }
}