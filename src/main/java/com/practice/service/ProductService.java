package com.practice.service;

import com.practice.entity.Product;
import com.practice.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {
    private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct(Product product) {
        Product saved = productRepository.save(product);
        return saved;
    }

    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    public Optional<Product> findByIdOrName(Long id ,String name){
        return  productRepository.findByIdAndName(id,name);
    }
    public void deleteById(long id){
      productRepository.deleteById(id);
    }
}