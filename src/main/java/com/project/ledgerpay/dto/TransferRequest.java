package com.project.ledgerpay.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TransferRequest(
        @Schema(example = "6")
        @NotNull(message = "toWalletId is required")
        Long toWalletId,

        @Schema(description = "Amount in paise", example = "10000")
        @NotNull(message = "amountPaise is required")
        @Positive(message = "amountPaise must be greater than 0")
        Long amountPaise
) {
}
