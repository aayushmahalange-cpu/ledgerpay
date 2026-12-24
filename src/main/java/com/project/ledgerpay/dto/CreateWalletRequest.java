package com.project.ledgerpay.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateWalletRequest(
        @Schema(description = "Id of an existing user who has no wallet yet", example = "4")
        @NotNull(message="userId is required")
        @Positive(message="userId must be positive")
        Long userId) {

}
