package com.omer.ecommercebackend.service;

import com.omer.ecommercebackend.dto.OrderDTO;

import java.util.List;

public interface OrderService {

    OrderDTO placeOrder(OrderDTO orderDTO);

    List<OrderDTO> getOrdersByUser(String userEmail);

    OrderDTO getOrderById(Long id);

}