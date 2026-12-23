package com.project.ledgerpay.controller;

import com.project.ledgerpay.entity.Wallet;
import com.project.ledgerpay.service.WalletService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService){
        this.walletService=walletService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Wallet createWallet(@RequestParam Long userId){
        return walletService.createWallet(userId);
    }

    @GetMapping("/{id}")
    public Wallet getWallet(@PathVariable Long id){
        return walletService.getWallet(id);
    }
}
