package com.project.ledgerpay.controller;

import com.project.ledgerpay.dto.CreateWalletRequest;
import com.project.ledgerpay.dto.WalletResponse;
import com.project.ledgerpay.entity.Wallet;
import com.project.ledgerpay.service.WalletService;
import jakarta.validation.Valid;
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
    public WalletResponse createWallet(@Valid @RequestBody CreateWalletRequest request){
        return WalletResponse.from(walletService.createWallet(request.userId()));
    }

    @GetMapping("/{id}")
    public WalletResponse getWallet(@PathVariable Long id){

        return WalletResponse.from(walletService.getWallet(id));
    }
}
