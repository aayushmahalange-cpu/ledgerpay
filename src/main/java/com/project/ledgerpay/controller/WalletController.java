package com.project.ledgerpay.controller;

import com.project.ledgerpay.dto.CreateWalletRequest;
import com.project.ledgerpay.dto.WalletResponse;
import com.project.ledgerpay.entity.Wallet;
import com.project.ledgerpay.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Wallets", description = "Create and view wallets")
@RestController
@RequestMapping("/api/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService){
        this.walletService=walletService;
    }

    @Operation(summary = "Create a wallet for an existing user",
            description = "404 if the user doesn't exist, 409 if they already have a wallet")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WalletResponse createWallet(@Valid @RequestBody CreateWalletRequest request){
        return WalletResponse.from(walletService.createWallet(request.userId()));
    }

    @Operation(summary = "Get a wallet by id",
            description = "Balance is in paise: 1050 = ₹10.50. 404 if not found")
    @GetMapping("/{id}")
    public WalletResponse getWallet(@PathVariable Long id){

        return WalletResponse.from(walletService.getWallet(id));
    }
}
