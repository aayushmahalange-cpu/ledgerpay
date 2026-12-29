package com.project.ledgerpay.controller;

import com.project.ledgerpay.dto.CreateWalletRequest;
import com.project.ledgerpay.dto.WalletResponse;
import com.project.ledgerpay.entity.Wallet;
import com.project.ledgerpay.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Wallets", description = "view your wallets")
@RestController
@RequestMapping("/api/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService){
        this.walletService=walletService;
    }

    @Operation(summary = "Get your own wallet",
            description = "Balance is in paise: 1050 = ₹10.50")
    @GetMapping("/me")
    public WalletResponse getWallet(Authentication authentication){
        return WalletResponse.from(walletService.getMyWallet(authentication.getName()));
    }
}
