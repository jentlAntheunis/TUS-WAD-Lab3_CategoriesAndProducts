package com.example.lab3_productsandcategories.repository;

import com.example.lab3_productsandcategories.domain.Product;
import com.example.lab3_productsandcategories.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategory(Category category);
}
