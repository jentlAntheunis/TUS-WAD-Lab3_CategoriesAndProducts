package com.example.lab3_productsandcategories.service;

import com.example.lab3_productsandcategories.domain.Product;
import com.example.lab3_productsandcategories.domain.Category;
import com.example.lab3_productsandcategories.repository.ProductRepository;
import com.example.lab3_productsandcategories.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.getReferenceById(id);
    }

    public List<Product> getProductsByCategory(Long categoryId) {
        Category category = categoryRepository.getReferenceById(categoryId);
        return productRepository.findByCategory(category);
    }

    public Product createProduct(Long categoryId, Product product) {
        Category category = categoryRepository.getReferenceById(categoryId);
        product.setCategory(category);
        if (Objects.equals(product.getName(), "") || Objects.equals(product.getName(), null)) {return null;}
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}

