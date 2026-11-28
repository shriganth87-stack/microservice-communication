package com.example.notification_service;

import lombok.Data;

@Data
public class Order {
    private Long orderId;
    private Long productId;
    private Integer quantity;
    private Double price;
    private String status;
}
