package com.example.inventory.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.inventory.entity.Product;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    boolean existsBySku(String sku);

}
