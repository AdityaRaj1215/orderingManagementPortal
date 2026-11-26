package com.aditya.platform.product.dto;

import java.math.BigDecimal;
import java.util.UUID;



import com.aditya.platform.product.entity.BillingInterval;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

public record CreateProductPriceRequest(

        @NotNull
        @DecimalMin(value = "0.01")
        BigDecimal amount,

        @NotNull
        @Pattern(regexp = "^[A-Z]{3}$",
                message = "Currency must be a 3-letter uppercase code")
        String currency,

        @NotNull
        BillingInterval billingInterval

) {}
