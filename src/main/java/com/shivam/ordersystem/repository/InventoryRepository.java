package com.shivam.ordersystem.repository;

import com.shivam.ordersystem.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;


public interface InventoryRepository extends JpaRepository<Inventory,Long> {
    Optional<Inventory> findByProductId(Long productId);

    @Modifying
    @Query("""
            update Inventory i set i.availableQuantity = i.availableQuantity - :qty 
            where i.productId = :productId
            and i.availableQuantity >= :qty
            """)
    int reduceStock(@Param("productId") Long productId,@Param("qty") int qty);
}
