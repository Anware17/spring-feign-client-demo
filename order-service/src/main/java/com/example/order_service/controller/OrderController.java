package com.example.order_service.controller;


import com.example.order_service.repository.OrderRepository;
import com.example.order_service.response.OrderResponse;
import com.example.order_service.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderRepository orderRepository;

    @GetMapping("/{userId}")
    public ResponseEntity<OrderResponse> getOrderByUserId(@PathVariable("userId")  Long userId) {
        OrderResponse orderResponse = orderService.findOrderByUserId(userId);
        return ResponseEntity.status(HttpStatus.OK).body(orderResponse);
    }

}
