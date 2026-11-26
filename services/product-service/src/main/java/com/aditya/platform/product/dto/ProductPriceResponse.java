package com.aditya.platform.product.dto;



import com.aditya.platform.product.entity.BillingInterval;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record ProductPriceResponse(
        UUID id,
        BigDecimal amount,
        String currency,
        BillingInterval billingInterval,
        Instant effectiveFrom
) {}
