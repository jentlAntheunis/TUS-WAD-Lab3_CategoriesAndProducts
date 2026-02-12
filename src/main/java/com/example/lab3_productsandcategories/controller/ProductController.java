package com.example.lab3_productsandcategories.controller;

import com.example.lab3_productsandcategories.domain.Product;
import com.example.lab3_productsandcategories.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    private final ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/categories/{categoryId}/products")
    public List<Product> getProductsByCategory(@PathVariable Long categoryId) {
        return productService.getProductsByCategory(categoryId);
    }

    @PostMapping("/categories/{categoryId}/products")
    public Product createProduct(@PathVariable Long categoryId, @RequestBody Product product) {
        return productService.createProduct(categoryId, product);
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}
