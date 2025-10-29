package com.example.user_service.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UserResponse {
    private int id;
    private String name;
    private String email;
    private String phone;
    private LocalDateTime createdAt;
    public OrderResponse orderResponse;
}
