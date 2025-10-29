package com.example.user_service.feignclient;

import com.example.user_service.response.OrderResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "order-service", url = "http://localhost:8082", path = "/order-service")
public interface OrderClient {
    @GetMapping(value = "/order/{userId}")
    ResponseEntity<OrderResponse> getOrderByUserId(@PathVariable Long userId);

}
