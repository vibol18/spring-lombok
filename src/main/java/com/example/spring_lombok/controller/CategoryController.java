package com.example.spring_lombok.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categor")
public class CategoryController {
    @GetMapping("/getAllCategory")
    
}
