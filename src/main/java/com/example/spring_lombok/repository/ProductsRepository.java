package com.example.spring_lombok.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.spring_lombok.entity.Product;

public interface  ProductsRepository
 extends JpaRepository<Product,Long>{
    
}
