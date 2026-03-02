package com.shivam.ordersystem.config;

import com.shivam.ordersystem.entity.Inventory;
import com.shivam.ordersystem.entity.Product;
import com.shivam.ordersystem.repository.InventoryRepository;
import com.shivam.ordersystem.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer {
    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;

    @PostConstruct
    public void loadData(){

        if(productRepository.count()==0){
            Product product = Product.builder().name("iPhone 15 pro").price(130000.0).build();
            Product product2 = Product.builder().name("Ston Beam speaker").price(2000.0).build();

            List<Product> pro = new ArrayList<>();
            pro.add(product);
            pro.add(product2);
            productRepository.saveAll(pro);

            Inventory inventory = Inventory.builder().productId(product.getId()).availableQuantity(100).build();
            Inventory inventory2 = Inventory.builder().productId(product2.getId()).availableQuantity(100).build();

            List<Inventory> inv = new ArrayList<>();
            inv.add(inventory);
            inv.add(inventory2);
            inventoryRepository.saveAll(inv);
        }
    }
}
