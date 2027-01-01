package com.project.ledgerpay.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DepositRequest(
        @Schema(description="Amount in paise", example="50000")
        @NotNull(message="amountPaise is required")
        @Positive(message="amountPaise must be greater than 0")
        @Max(value=10_000_000, message="maximum deposit is 1,00,000 rupees")
        Long amountPaise
) { }
