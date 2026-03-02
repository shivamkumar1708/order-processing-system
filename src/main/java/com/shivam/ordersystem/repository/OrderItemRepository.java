package com.shivam.ordersystem.repository;

import com.shivam.ordersystem.entity.Order;
import com.shivam.ordersystem.entity.OrderItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long> {

}
