package com.example.lab3_productsandcategories.service;

import com.example.lab3_productsandcategories.domain.Category;
import com.example.lab3_productsandcategories.domain.Product;
import com.example.lab3_productsandcategories.repository.CategoryRepository;
import com.example.lab3_productsandcategories.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public CategoryService(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    public List<Category> getCategories() {
        return categoryRepository.findAll();
    }

    public Category getCategoryById(Long id) {
        return categoryRepository.getReferenceById(id);
    }

    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }

    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }

    public String deleteCategoryIfEmpty(Long id) {
        Category category = categoryRepository.getReferenceById(id);
        if (productRepository.findByCategory(category).isEmpty()) {
            categoryRepository.deleteById(id);
            return "Category has been deleted";
        }
        return "Category has not been deleted, products inside";
    }
}
