
package com.example.inventory.controller;
import java.util.List;
import java.util.UUID;
import com.example.inventory.dto.StockReleaseRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.inventory.dto.ProductRequest;
import com.example.inventory.dto.ProductResponse;
import com.example.inventory.dto.StockReservationRequest;
import com.example.inventory.dto.StockReservationResponse;
import com.example.inventory.service.ProductService;
import com.example.inventory.dto.StockConfirmationRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/inventory/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // 1. Create product
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(
            @Valid @RequestBody ProductRequest request) {

        return productService.createProduct(request);
    }

    // 2. Get all products
    @GetMapping
    public List<ProductResponse> getAllProducts() {

        return productService.getAllProducts();
    }

    // 3. Get product by ID
    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable UUID id) {

        return productService.getProductById(id);
    }

    // 4. Update product
    @PutMapping("/{id}")
    public ProductResponse updateProduct(
            @PathVariable UUID id,
            @Valid @RequestBody ProductRequest request) {

        return productService.updateProduct(id, request);
    }
 // 5. Delete product
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable UUID id) {

        productService.deleteProduct(id);
    }
    
    @PostMapping("/reserve")
    public ResponseEntity<StockReservationResponse> reserveStock(
            @Valid @RequestBody StockReservationRequest request) {

        StockReservationResponse response = productService.reserveStock(request);

        return ResponseEntity.ok(response);
    }
    @PostMapping("/release")
    public ResponseEntity<StockReservationResponse> releaseStock(
            @Valid @RequestBody StockReleaseRequest request) {

        StockReservationResponse response = productService.releaseStock(request);

        return ResponseEntity.ok(response);
    }
    @PostMapping("/confirm")
    public ResponseEntity<StockReservationResponse> confirmStock(
            @Valid @RequestBody StockConfirmationRequest request) {

        StockReservationResponse response = productService.confirmStock(request);

        return ResponseEntity.ok(response);
    }
}
