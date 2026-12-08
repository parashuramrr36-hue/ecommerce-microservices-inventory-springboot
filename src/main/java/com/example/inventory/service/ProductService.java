
package com.example.inventory.service;

import java.util.List;
import java.util.UUID;
import com.example.inventory.dto.StockConfirmationRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.inventory.dto.StockReleaseRequest;
import com.example.inventory.dto.ProductRequest;
import com.example.inventory.dto.ProductResponse;
import com.example.inventory.dto.StockReservationRequest;
import com.example.inventory.dto.StockReservationResponse;
import com.example.inventory.entity.Product;
import com.example.inventory.mapper.ProductMapper;
import com.example.inventory.repository.ProductRepository;

@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository,
                          ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    // Create a new product
    public ProductResponse createProduct(ProductRequest request) {

        if (productRepository.existsBySku(request.getSku())) {
            throw new IllegalArgumentException("Product SKU already exists");
        }

        Product product = productMapper.toEntity(request);

        Product savedProduct = productRepository.save(product);

        return productMapper.toResponse(savedProduct);
    }

    // Get all products
    public List<ProductResponse> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }

    // Get product by ID
    public ProductResponse getProductById(UUID id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Product not found"));

        return productMapper.toResponse(product);
    }

    // Update product
    public ProductResponse updateProduct(UUID id, ProductRequest request) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Product not found"));

        if (!product.getSku().equals(request.getSku())
                && productRepository.existsBySku(request.getSku())) {
            throw new IllegalArgumentException("Product SKU already exists");
        }

        product.setSku(request.getSku());
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setAvailableQuantity(request.getAvailableQuantity());

        Product updatedProduct = productRepository.save(product);

        return productMapper.toResponse(updatedProduct);
    }

    // Delete product
    public void deleteProduct(UUID id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Product not found"));

        productRepository.delete(product);
    }

    // Reserve stock
    public StockReservationResponse reserveStock(StockReservationRequest request) {

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Product not found"));

        if (product.getAvailableQuantity() < request.getQuantity()) {
            throw new IllegalArgumentException("Insufficient stock available");
        }

        product.setAvailableQuantity(
                product.getAvailableQuantity() - request.getQuantity()
        );

        product.setReservedQuantity(
                product.getReservedQuantity() + request.getQuantity()
        );

        productRepository.save(product);

        StockReservationResponse response = new StockReservationResponse();

        response.setProductId(product.getId());
        response.setReservedQuantity(product.getReservedQuantity());
        response.setAvailableQuantity(product.getAvailableQuantity());
        response.setMessage("Stock reserved successfully");

        return response;
    }
 // Release reserved stock
    public StockReservationResponse releaseStock(StockReleaseRequest request) {

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Product not found"));

        if (product.getReservedQuantity() < request.getQuantity()) {
            throw new IllegalArgumentException(
                    "Release quantity cannot exceed reserved stock");
        }

        product.setReservedQuantity(
                product.getReservedQuantity() - request.getQuantity()
        );

        product.setAvailableQuantity(
                product.getAvailableQuantity() + request.getQuantity()
        );

        productRepository.save(product);

        StockReservationResponse response = new StockReservationResponse();

        response.setProductId(product.getId());
        response.setReservedQuantity(product.getReservedQuantity());
        response.setAvailableQuantity(product.getAvailableQuantity());
        response.setMessage("Reserved stock released successfully");

        return response;
    }
 // Confirm reserved stock
    public StockReservationResponse confirmStock(StockConfirmationRequest request) {

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Product not found"));

        if (product.getReservedQuantity() < request.getQuantity()) {
            throw new IllegalArgumentException(
                    "Confirmation quantity cannot exceed reserved stock");
        }

        product.setReservedQuantity(
                product.getReservedQuantity() - request.getQuantity()
        );

        productRepository.save(product);

        StockReservationResponse response = new StockReservationResponse();

        response.setProductId(product.getId());
        response.setReservedQuantity(product.getReservedQuantity());
        response.setAvailableQuantity(product.getAvailableQuantity());
        response.setMessage("Stock confirmed successfully");

        return response;
    }
}
