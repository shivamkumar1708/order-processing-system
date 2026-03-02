package com.shivam.ordersystem.dto;

import com.shivam.ordersystem.entity.OrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateOrderStatusRequest {
    @NotNull
    private OrderStatus orderStatus;
}
