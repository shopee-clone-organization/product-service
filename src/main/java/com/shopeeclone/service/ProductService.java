package com.shopeeclone.service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import com.shopeeclone.repository.ProductRepository;
import com.shopeeclone.dto.ProductRequest;
import com.shopeeclone.dto.ProductResponse;
import com.shopeeclone.mapper.ProductMapper;
import com.shopeeclone.model.Product;

public class ProductService {
    // Injects ProductRepository and ProductMapper for data access and mapping
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductMapper productMapper;

    // Retrieves all products from the database
    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return products.stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
    }

    // Retrieves a product by its ID
    public ProductResponse getProductById(String id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        return productMapper.toDto(product);
    }

    // Creates a new product
    public ProductResponse createProduct(ProductRequest productRequest) {
        Product product = productMapper.toEntity(productRequest);
        product.setId(UUID.randomUUID().toString()); // Generates a unique ID for the new product
        Product savedProduct = productRepository.save(product);
        return productMapper.toDto(savedProduct);
    }

    // Updates an existing product
    public ProductResponse updateProduct(String id, ProductRequest productRequest) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        // Updates existing product details with new values from productRequest
        existingProduct.setName(productRequest.getName());
        existingProduct.setDescription(productRequest.getDescription());
        existingProduct.setPrice(productRequest.getPrice());
        existingProduct.setStock(productRequest.getStock());
        existingProduct.setCategory(productRequest.getCategory());

        Product updatedProduct = productRepository.save(existingProduct);
        return productMapper.toDto(updatedProduct);
    }

    // Deletes a product by its ID
    public void deleteProduct(String id) {
        productRepository.deleteById(id);
    }

    
}
