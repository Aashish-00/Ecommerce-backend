package com.EcommerceBackend.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.EcommerceBackend.dto.ProductDto;
import com.EcommerceBackend.entity.Product;
import com.EcommerceBackend.repository.ProductRepository;

@Service
public class ProductService {
  
    private final ProductRepository repo;

    public ProductService(ProductRepository repo){
        this.repo = repo;
    }
    
    public Product createProduct(@RequestBody Product product) {
        Product p = Product.builder()
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .build();

                return repo.save(p);
    }
    
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product getProductById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product updateProduct(@PathVariable Long id, @RequestBody ProductDto dto) {
        Product p = getProductById(id);
                p.setName(dto.getName());
                p.setDescription(dto.getDescription());
                p.setPrice(dto.getPrice());
                
                return repo.save(p);

    }

    public void deleteProduct(Long id) {
        repo.deleteById(id);
    }
}