package com.shivam.ordersystem.service;

import com.shivam.ordersystem.entity.Product;
import com.shivam.ordersystem.exception.ProductNotFoundException;
import com.shivam.ordersystem.repository.ProductRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository=productRepository;
    }
    
    public Page<Product> getProducts(Pageable pageable){
        return productRepository.findAll(pageable);
    }

@Cacheable(value = "products",key = "#id")
    public Product getProductById(Long id){
    System.out.println("Fetching from DB...");
     return productRepository.findById(id).orElseThrow(()->new ProductNotFoundException(id));
    }

@CacheEvict(value = "products",key ="#product.id")
public Product updateProduct(Product product){
        return productRepository.save(product);
}

}
