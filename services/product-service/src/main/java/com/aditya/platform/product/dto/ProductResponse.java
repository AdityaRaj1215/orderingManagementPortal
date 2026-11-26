package com.aditya.platform.product.dto;


import com.aditya.platform.product.entity.ProductStatus;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record ProductResponse(
        UUID id,
        String name,
        String description,
        ProductStatus status,
        Instant createdAt,
        List<ProductPriceResponse> prices
) {}
