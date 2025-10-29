package com.example.order_service.response;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class OrderResponse {
    private int id;
    private String productName;
    private int quantity;

}