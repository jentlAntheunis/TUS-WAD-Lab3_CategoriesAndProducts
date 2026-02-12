package com.example.lab3_productsandcategories.domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Product> products = new ArrayList<>();

    public Category() {}

    // Getters
    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }
    public void setName(String description) {
        this.name = description;
    }
}
