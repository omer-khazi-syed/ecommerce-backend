package com.omer.ecommercebackend.controller;


import com.omer.ecommercebackend.dto.OrderDTO;
import com.omer.ecommercebackend.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/orders")
@CrossOrigin("*")
public class OrderController {


    @Autowired
    private OrderService orderService;



    // Place Order
    @PostMapping
    public OrderDTO placeOrder(
            @RequestBody OrderDTO orderDTO
    ){

        return orderService.placeOrder(orderDTO);

    }




    // Get Order By Id
    @GetMapping("/{id}")
    public OrderDTO getOrderById(
            @PathVariable Long id
    ){

        return orderService.getOrderById(id);

    }





    // Get Orders By User Email
    @GetMapping("/user/{email}")
    public List<OrderDTO> getOrdersByUser(
            @PathVariable String email
    ){

        return orderService.getOrdersByUser(email);

    }

}