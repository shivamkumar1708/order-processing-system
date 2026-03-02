package com.shivam.ordersystem.repository;

import com.shivam.ordersystem.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRespository extends JpaRepository<Order,Long> {

    public Page<Order> findByUserid(Long userId, Pageable pageable);
}
