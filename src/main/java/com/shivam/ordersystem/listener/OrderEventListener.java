package com.shivam.ordersystem.listener;

import com.shivam.ordersystem.event.OrderCreatedEvent;
import com.shivam.ordersystem.service.AuditService;
import com.shivam.ordersystem.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderEventListener  {
    private final NotificationService notificationService;
    private final AuditService auditService;

    @Async
    @EventListener
    public void handleOrderCreation(OrderCreatedEvent orderCreatedEvent){
        log.info("Received OrderCreation event for orderId: {}",orderCreatedEvent.getOrderId());
        auditService.logAction("ORDER_CREATED",orderCreatedEvent.getOrderId(),"ORDER");
        notificationService.sendOrderNotification(orderCreatedEvent.getOrderId());
    }
}
