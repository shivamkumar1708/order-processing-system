package com.shivam.ordersystem.controller;

import com.shivam.ordersystem.dto.OrderRequest;
import com.shivam.ordersystem.dto.OrderResponse;
import com.shivam.ordersystem.dto.UpdateOrderStatusRequest;
import com.shivam.ordersystem.entity.Order;
import com.shivam.ordersystem.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<?> createOrder(@Valid @RequestBody OrderRequest orderRequest){
        return orderService.createOrder(orderRequest);
    }

    @GetMapping("/user/{userId}")
    public Page<OrderResponse> getOrders(@PathVariable Long userId, Pageable pageable){
        return orderService.getUserOrders(userId,pageable);
    }
    @PatchMapping("/changeStatus/{orderId}")
    public ResponseEntity<OrderResponse>updateOrderStatus( @RequestBody UpdateOrderStatusRequest updateOrderStatusRequest,@PathVariable Long orderId){
        return orderService.updateStatus(orderId,updateOrderStatusRequest.getOrderStatus());
    }

}
