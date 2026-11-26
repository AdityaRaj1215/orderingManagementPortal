package com.aditya.platform.product.service;



import com.aditya.platform.product.dto.CreateProductRequest;
import com.aditya.platform.product.dto.CreateProductPriceRequest;
import com.aditya.platform.product.dto.ProductResponse;
import com.aditya.platform.product.dto.ProductPriceResponse;
import com.aditya.platform.product.entity.Product;
import com.aditya.platform.product.entity.ProductPrice;
import com.aditya.platform.product.entity.ProductStatus;
import com.aditya.platform.product.repository.ProductRepository;
import com.aditya.platform.product.repository.ProductPriceRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductPriceRepository productPriceRepository;

    public ProductService(
            ProductRepository productRepository,
            ProductPriceRepository productPriceRepository) {
        this.productRepository = productRepository;
        this.productPriceRepository = productPriceRepository;
    }

    @Transactional
    public ProductResponse createProduct(CreateProductRequest request) {

        Product product = new Product(
                request.name(),
                request.description()
        );

        Product savedProduct = productRepository.save(product);

        return mapToProductResponse(savedProduct, List.of());
    }

    @Transactional
    public ProductPriceResponse addProductPrice(
            UUID productId,
            CreateProductPriceRequest request) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Product not found"));

        if (product.getStatus() != ProductStatus.ACTIVE) {
            throw new IllegalStateException(
                    "Cannot add a price to an inactive product");
        }

        ProductPrice price = new ProductPrice(
                product,
                request.amount(),
                request.currency(),
                request.billingInterval()
        );

        ProductPrice savedPrice = productPriceRepository.save(price);

        return mapToPriceResponse(savedPrice);
    }

    @Transactional(readOnly = true)
    public ProductResponse getProduct(UUID productId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Product not found"));

        List<ProductPriceResponse> prices =
                productPriceRepository.findByProductId(productId)
                        .stream()
                        .map(this::mapToPriceResponse)
                        .toList();

        return mapToProductResponse(product, prices);
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> getActiveProducts() {

        return productRepository.findByStatus(ProductStatus.ACTIVE)
                .stream()
                .map(product -> {
                    List<ProductPriceResponse> prices =
                            productPriceRepository
                                    .findByProductId(product.getId())
                                    .stream()
                                    .map(this::mapToPriceResponse)
                                    .toList();

                    return mapToProductResponse(product, prices);
                })
                .toList();
    }

    @Transactional
    public ProductResponse updateProductStatus(
            UUID productId,
            ProductStatus status) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Product not found"));

        product.setStatus(status);

        Product savedProduct = productRepository.save(product);

        List<ProductPriceResponse> prices =
                productPriceRepository.findByProductId(productId)
                        .stream()
                        .map(this::mapToPriceResponse)
                        .toList();

        return mapToProductResponse(savedProduct, prices);
    }

    private ProductResponse mapToProductResponse(
            Product product,
            List<ProductPriceResponse> prices) {

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getStatus(),
                product.getCreatedAt(),
                prices
        );
    }

    private ProductPriceResponse mapToPriceResponse(ProductPrice price) {

        return new ProductPriceResponse(
                price.getId(),
                price.getAmount(),
                price.getCurrency(),
                price.getBillingInterval(),
                price.getEffectiveFrom()
        );
    }
}
