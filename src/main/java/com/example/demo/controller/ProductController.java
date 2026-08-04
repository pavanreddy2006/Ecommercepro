package com.example.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;


@Controller
public class ProductController {


    @Autowired
    private ProductRepository productRepository;



    @GetMapping("/products")
    public String products(Model model){

        model.addAttribute("products",
                productRepository.findAll());

        return "products";
    }



    @PostMapping("/save-product")
    public String saveProduct(Product product){

        productRepository.save(product);

        return "redirect:/products";
    }



    
    @GetMapping("/success")
    public String success() {
        return "success";
    }

}