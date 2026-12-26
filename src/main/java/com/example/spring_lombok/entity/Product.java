package com.example.spring_lombok.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
@Entity
@Table(name = "products")
@Getter
@Setter
@AllArgsConstructor
//create all Constructor
@NoArgsConstructor
//Argument
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull(message = "Name is Required")
    @NotBlank(message = "Cannot using space to create")
    @Column(name = "name",nullable = false)
    private String name;
    @Column(name = "price",nullable = false)
    private double price;
    @Column(name = "stock",nullable = false)
    private int stock;
}
