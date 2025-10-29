package com.example.order_service.service;

import com.example.order_service.entity.Order;
import com.example.order_service.repository.OrderRepository;
import com.example.order_service.response.OrderResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;

import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ModelMapper modelMapper;

    public OrderResponse findOrderByUserId(Long userId) {
        Optional<Order> orderByUserId  = orderRepository.findOrderByUserId(userId);
        OrderResponse orderResponse = modelMapper.map(orderByUserId,OrderResponse.class);
        return orderResponse;
    }
}
