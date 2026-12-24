package com.project.ledgerpay.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateWalletRequest(@NotNull(message="userId is required")
                                  @Positive(message="userId must be positive")
                                  Long userId) {

}
