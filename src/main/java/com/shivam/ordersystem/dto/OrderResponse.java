package com.shivam.ordersystem.dto;

import com.shivam.ordersystem.entity.Order;
import com.shivam.ordersystem.entity.Product;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class OrderResponse {

    private Product product;
    private Long orderId;
    private Long userId;
    private int quantity;
    private Double totalAmont;
    private String status;
    private LocalDateTime createdAt;
}
