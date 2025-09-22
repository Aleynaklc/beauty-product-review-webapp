package com.example.usermanagement;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }
    
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    public Product saveProduct(Product product) {
        return productRepository.save(product);
       }
    
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategoryIgnoreCase(category);
    	}
    
    public void addProduct(String name, String category, String description) {
        Product product = new Product();
        product.setName(name);
        product.setCategory(category);
        product.setDescription(description);
        productRepository.save(product);
       
        
    }

    public void deleteProductById(Long id) {
        productRepository.deleteById(id);
    }

   
    
    public List<Product> findAll() {
        return productRepository.findAll();
    }
    
    
    
    //YENI EKLENENLER 
    public List<String> findAllCategories() {
        return productRepository.findAll()
                .stream()
                .map(Product::getCategory)
                .distinct()
                .collect(Collectors.toList());
    }

    public List<Product> findByCategory(String category) {
        return productRepository.findByCategory(category);
    }public List<String> getAllCategories() {
        return productRepository.findDistinctCategories();
    }

   

    public Object findById(Long id) {
        return productRepository.findById(id);
    }

}