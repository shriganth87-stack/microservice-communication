package com.example.order_service.client;

import com.example.order_service.Product;
import com.example.order_service.ProductRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "product-service", url = "${product.service.url}")
public interface ProductClient {

    @GetMapping("/product")
    public ResponseEntity<List<Product>> getProducts();

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id);

    @PostMapping("/product/create")
    public ResponseEntity<String> createProduct(@RequestBody ProductRequest request);

    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable Long id, @RequestBody ProductRequest request);

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id);
}
