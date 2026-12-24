package com.project.ledgerpay.dto;

import com.project.ledgerpay.entity.Wallet;

public record WalletResponse(Long id, Long userId, long balance) {
    public static WalletResponse from (Wallet wallet){
        return new WalletResponse(wallet.getId(),wallet.getUserId(),wallet.getBalance());
    }
}
