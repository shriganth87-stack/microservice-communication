package com.example.order_service;

import com.example.order_service.client.ProductClient;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class OrderService {
    private final ProductClient productClient;

    public ResponseEntity<List<Product>> getProducts() {
        return productClient.getProducts();
    }

    public ResponseEntity<Product> getProductById(Long id) {
        return productClient.getProductById(id);
    }

    public ResponseEntity<String> createProduct(ProductRequest request) {
        return productClient.createProduct(request);
    }

    public ResponseEntity<String> updateProduct(Long id, ProductRequest request) {
        return productClient.updateProduct(id, request);
    }

    public ResponseEntity<String> deleteProductById(Long id) {
        return productClient.deleteProduct(id);
    }
}
