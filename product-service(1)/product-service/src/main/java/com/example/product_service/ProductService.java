package com.example.product_service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProductService {
    private final ProductRepo productRepo;

    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepo.findById(id);
    }

    public String createProduct(Product product) {
        productRepo.save(product);
        return "Product Id:" + product.getId() + " created successfully...";
    }

    public String updateProduct(Long id, Product product) {
        Optional<Product> existingProduct = productRepo.findById(id);
        if (existingProduct.isPresent()) {
            Product existsProduct = existingProduct.get();
            existsProduct.setName(product.getName());
            existsProduct.setPrice(product.getPrice());
            productRepo.save(existsProduct);
            return "Product Id:" + id + " updated successfully...";
        }
        return "Product Id:" + id + " not found...";
    }

    public String deleteProduct(Long id) {
        Optional<Product> isExists = productRepo.findById(id);
        if (isExists.isPresent()) {
            productRepo.deleteById(id);
            return "Product Id:" + id + " deleted successfully...";
        }
        return "Product Id:" + id + " not found!";
    }

}
