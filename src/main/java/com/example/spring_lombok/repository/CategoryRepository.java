package com.example.spring_lombok.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.spring_lombok.entity.Categories;

public interface CategoryRepository extends JpaRepository<Categories,Long>{
    
}
