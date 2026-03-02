package com.shivam.ordersystem.service;

import com.shivam.ordersystem.dto.OrderRequest;
import com.shivam.ordersystem.dto.OrderResponse;
import com.shivam.ordersystem.entity.*;
import com.shivam.ordersystem.event.OrderCreatedEvent;
import com.shivam.ordersystem.exception.InvalidOrderStatusException;
import com.shivam.ordersystem.exception.OrderNotFoundException;
import com.shivam.ordersystem.exception.OutOfStockException;
import com.shivam.ordersystem.exception.ProductNotFoundException;
import com.shivam.ordersystem.repository.InventoryRepository;
import com.shivam.ordersystem.repository.OrderRespository;
import com.shivam.ordersystem.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;


import java.time.LocalDateTime;

import java.util.List;


@Service
@RequiredArgsConstructor
public class OrderService {

    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;
    private final OrderRespository orderRespository;
    private final ApplicationEventPublisher applicationEventPublisher;

    @Transactional
    public ResponseEntity<OrderResponse> createOrder(OrderRequest orderRequest){
        Product product=productRepository.findById(orderRequest.getProductId()).orElseThrow(()->new ProductNotFoundException(orderRequest.getProductId()));
        Inventory inventory =inventoryRepository.findByProductId(product.getId()).orElseThrow(()->new ProductNotFoundException(orderRequest.getProductId()));

        if(inventory.getAvailableQuantity()<orderRequest.getQuantity()){
            throw new OutOfStockException(product.getId());
        }
        int updatedrow = inventoryRepository.reduceStock(product.getId(),orderRequest.getQuantity());
        if(updatedrow==0){
            throw new RuntimeException("Something Went wrong");
        }
        inventory.setAvailableQuantity(inventory.getAvailableQuantity()-orderRequest.getQuantity());

        OrderItem orderItem = OrderItem.builder()
                .productId(product.getId())
                .quantity(orderRequest.getQuantity())
                .price(product.getPrice())
                .build();
        Order order = Order.builder()
                .orderItem(List.of(orderItem))
                .userid(orderRequest.getUserId())
                .createdAt(LocalDateTime.now())
                .status(OrderStatus.CONFIRMED)
                .totalAmount(product.getPrice()*orderRequest.getQuantity())
                .build();
        orderItem.setOrder(order);

         Order savedOrder=orderRespository.save(order);
         //notify user for order
        applicationEventPublisher.publishEvent(new OrderCreatedEvent(this, order.getId()));
         OrderResponse orderResponse = OrderResponse.builder()
                 .orderId(savedOrder.getId())
                 .userId(savedOrder.getUserid())
                 .totalAmont(savedOrder.getTotalAmount())
                 .quantity(orderRequest.getQuantity())
                 .status(savedOrder.getStatus().name())
                 .createdAt(savedOrder.getCreatedAt())
                 .product(product)
                 .build();



         return ResponseEntity.status(HttpStatus.CREATED).body(orderResponse);
    }


    public Page<OrderResponse> getUserOrders(Long userId, Pageable pageable){


               return orderRespository.findByUserid(userId,pageable).map(order->
                   OrderResponse.builder()
                           .orderId(order.getId())
                           .userId(order.getUserid())
                           .totalAmont(order.getTotalAmount())
                           .status(order.getStatus().name())
                           .createdAt(order.getCreatedAt())
                           .build()
               );
    }

    @Transactional
    public ResponseEntity<OrderResponse> updateStatus(Long orderId,OrderStatus newStatus){
        Order order= orderRespository.findById(orderId).orElseThrow(()->new OrderNotFoundException(orderId));

         validateOrderTransition(order,newStatus);
         order.setStatus(newStatus);
         orderRespository.save(order);

             return ResponseEntity.status(HttpStatus.CREATED).body(
                 OrderResponse.builder()
                         .status(order.getStatus().name())
                         .orderId(orderId)
                         .userId(order.getUserid())
                         .createdAt(order.getCreatedAt())
                         .totalAmont(order.getTotalAmount())
                         .quantity(order.getOrderItem().size())
                         .build()
         );
    }
    private void validateOrderTransition(Order order,OrderStatus next){
        OrderStatus current = order.getStatus();
        if(current==OrderStatus.DELIVERED || current==OrderStatus.CANCELLED){
            throw new InvalidOrderStatusException(current,next);
        }



    }
}
