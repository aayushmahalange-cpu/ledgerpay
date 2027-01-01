package com.project.ledgerpay.dto;

import com.project.ledgerpay.entity.Transfer;

import java.time.Instant;

public record TransferResponse(Long id, Long fromWalletId, Long toWalletId, long amount, String status ,
                               Instant createdAt) {

    public static TransferResponse from(Transfer t){
        return new TransferResponse(
                t.getId(),
                t.getFromWallet().getId(),
                t.getToWallet().getId(),
                t.getAmount(),
                t.getStatus().name(),
                t.getCreatedAt());
    }
}
