package com.omer.ecommercebackend.service.impl;

import com.omer.ecommercebackend.dto.OrderDTO;
import com.omer.ecommercebackend.entity.Order;
import com.omer.ecommercebackend.exception.ResourceNotFoundException;
import com.omer.ecommercebackend.repository.OrderRepository;
import com.omer.ecommercebackend.service.OrderService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public OrderDTO placeOrder(OrderDTO orderDTO) {

        Order order = modelMapper.map(orderDTO, Order.class);

        order.setStatus("PLACED");

        Order savedOrder = orderRepository.save(order);

        return modelMapper.map(savedOrder, OrderDTO.class);
    }

    @Override
    public List<OrderDTO> getOrdersByUser(String userEmail) {

        return orderRepository.findByUserEmail(userEmail)
                .stream()
                .map(order -> modelMapper.map(order, OrderDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public OrderDTO getOrderById(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found with id: " + id));

        return modelMapper.map(order, OrderDTO.class);
    }
}