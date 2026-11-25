package com.example.order_service;

import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/order")
public class OrderController {
    private final OrderService orderService;

    private final RestTemplate restTemplate;
    private final WebClient webClient;

//    REST TEMPLATE
    @PostMapping("/create")
    public ResponseEntity<String> create(@RequestBody ProductRequest request) {
        ResponseEntity<String> response = restTemplate.postForEntity("http://localhost:8080/product/create", request, String.class);
        return ResponseEntity.status(HttpStatus.CREATED).body(response.getBody());
    }

    @GetMapping("")
    public ResponseEntity<List<Product>> getProducts() {
        ResponseEntity<List<Product>> allProducts = restTemplate.exchange("http://localhost:8080/product", HttpMethod.GET, null, new ParameterizedTypeReference<List<Product>>() {});
        return ResponseEntity.ok(allProducts.getBody());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        ResponseEntity<Product> product = restTemplate.exchange("http://localhost:8080/product/{id}", HttpMethod.GET, null, Product.class, id);
        return ResponseEntity.ok(product.getBody());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable Long id, @RequestBody ProductRequest request) {
        ResponseEntity<String> response = restTemplate.exchange("http://localhost:8080/product/{id}", HttpMethod.PUT, new HttpEntity<>(request), String.class, id);
        return ResponseEntity.ok(response.getBody());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        ResponseEntity<String> response = restTemplate.exchange("http://localhost:8080/product/{id}", HttpMethod.DELETE, null, String.class, id);
        return ResponseEntity.ok(response.getBody());
    }


//    WEB CLIENT
    @GetMapping("/webclient")
    public Mono<ResponseEntity<List<Product>>> getProductUsingWebclient() {
        return webClient
                .get()
                .uri("/product")
                .retrieve()
                .bodyToFlux(Product.class)
                .collectList()
                .map(ResponseEntity::ok);
    }

    @GetMapping("/webclient/{id}")
    public Mono<ResponseEntity<Product>> getProductUsingWebclient(@PathVariable Long id) {
        return webClient.get()
                .uri("/product/{id}", id)
                .retrieve()
                .bodyToMono(Product.class)
                .map(ResponseEntity::ok);
    }

    @PostMapping("/webclient/create")
    public Mono<ResponseEntity<String>> createProductUsingWebclient(@RequestBody ProductRequest request) {
        return webClient.post()
                .uri("/product/create")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .retrieve()
                .bodyToMono(String.class)
                .map(ResponseEntity::ok);
    }

    @PutMapping("/webclient/{id}")
    public Mono<ResponseEntity<String>> updateProductUsingWebclient(@PathVariable Long id, @RequestBody ProductRequest request) {
        return  webClient.put()
                .uri("/product/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .retrieve()
                .bodyToMono(String.class)
                .map(ResponseEntity::ok);
    }

    @DeleteMapping("/webclient/{id}")
    public Mono<ResponseEntity<String>> deleteProductUsingWebclient(@PathVariable Long id) {
        return webClient.delete()
                .uri("/product/{id}", id)
                .retrieve()
                .bodyToMono(String.class)
                .map(ResponseEntity::ok);
    }


//    FEIGN CLIENT
    @GetMapping("/feignclient")
    public ResponseEntity<List<Product>> getProductsUsingFeign() {
        return orderService.getProducts();
    }

    @GetMapping("/feignclient/{id}")
    public ResponseEntity<Product> getProductUsingFeign(@PathVariable Long id) {
        return orderService.getProductById(id);
    }

    @PostMapping("/feignclient/create")
    public ResponseEntity<String> createProductUsingFeign(@RequestBody ProductRequest request) {
        return orderService.createProduct(request);
    }

    @PutMapping("/feignclient/{id}")
    public ResponseEntity<String> updateProductUsingFeign(@PathVariable Long id, @RequestBody ProductRequest request) {
        return orderService.updateProduct(id, request);
    }

    @DeleteMapping("/feignclient/{id}")
    public ResponseEntity<String> deleteProductUsingFeign(@PathVariable Long id) {
        return orderService.deleteProductById(id);
    }
}
