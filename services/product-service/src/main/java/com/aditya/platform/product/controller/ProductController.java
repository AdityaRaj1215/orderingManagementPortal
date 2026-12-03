package com.aditya.platform.product.controller;


import com.aditya.platform.product.dto.CreateProductRequest;
import com.aditya.platform.product.dto.CreateProductPriceRequest;
import com.aditya.platform.product.dto.ProductResponse;
import com.aditya.platform.product.dto.ProductPriceResponse;
import com.aditya.platform.product.entity.ProductStatus;
import com.aditya.platform.product.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Create a new product
    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(
            @Valid @RequestBody CreateProductRequest request) {

        ProductResponse response =
                productService.createProduct(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    // Get product by ID
    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponse> getProduct(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                productService.getProduct(productId));
    }

    // Get all active products
    @GetMapping
    public ResponseEntity<List<ProductResponse>> getProducts() {

        return ResponseEntity.ok(
                productService.getActiveProducts());
    }

    // Add a price to an existing product
    @PostMapping("/{productId}/prices")
    public ResponseEntity<ProductPriceResponse> addProductPrice(
            @PathVariable UUID productId,
            @Valid @RequestBody CreateProductPriceRequest request) {

        ProductPriceResponse response =
                productService.addProductPrice(productId, request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    // Update product status
    @PatchMapping("/{productId}/status")
    public ResponseEntity<ProductResponse> updateProductStatus(
            @PathVariable UUID productId,
            @RequestParam ProductStatus status) {

        return ResponseEntity.ok(
                productService.updateProductStatus(productId, status));
    }
}
