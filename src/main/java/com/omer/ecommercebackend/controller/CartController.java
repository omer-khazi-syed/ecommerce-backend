package com.omer.ecommercebackend.controller;

import com.omer.ecommercebackend.dto.CartDTO;
import com.omer.ecommercebackend.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin("*")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping
    public CartDTO addToCart(@RequestBody CartDTO cartDTO) {
        return cartService.addToCart(cartDTO);
    }

    @GetMapping("/{email}")
    public List<CartDTO> getUserCart(@PathVariable String email) {
        return cartService.getUserCart(email);
    }

    @DeleteMapping("/{id}")
    public String removeFromCart(@PathVariable Long id) {

        cartService.removeFromCart(id);

        return "Item removed from cart successfully";
    }
}