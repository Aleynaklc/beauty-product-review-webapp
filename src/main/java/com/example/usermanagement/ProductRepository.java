package com.example.usermanagement;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProductRepository extends JpaRepository<Product, Long> {

List<Product> findByCategoryIgnoreCase(String category);

List<Product> findByCategory(String category);

@Query("SELECT DISTINCT p.category FROM Product p")
List<String> findDistinctCategories();
@Query("SELECT DISTINCT p.name FROM Product p")
List<String> findDistinctNameList();


List<Product>findAll();
}