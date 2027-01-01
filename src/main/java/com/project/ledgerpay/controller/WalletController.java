package com.project.ledgerpay.controller;
import com.project.ledgerpay.dto.DepositRequest;
import com.project.ledgerpay.service.TransferService;
import jakarta.validation.Valid;
import com.project.ledgerpay.dto.CreateWalletRequest;
import com.project.ledgerpay.dto.WalletResponse;
import com.project.ledgerpay.entity.Wallet;
import com.project.ledgerpay.repository.WalletRepository;
import com.project.ledgerpay.service.TransferService;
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
    private final TransferService transferService;
    public WalletController(WalletService walletService, TransferService transferService) {
        this.walletService = walletService;
        this.transferService = transferService;
    }
    @Operation(summary = "Get your own wallet",
            description = "Balance is in paise: 1050 = ₹10.50")
    @GetMapping("/me")
    public WalletResponse getWallet(Authentication authentication){
        return WalletResponse.from(walletService.getMyWallet(authentication.getName()));
    }

    @Operation(summary="Add money to your wallet",description ="Simulated deposit. Amount is in paise")
    @PostMapping("/me/deposit")
    public WalletResponse deposit(Authentication authentication, @Valid @RequestBody DepositRequest request){
        return WalletResponse.from(transferService.deposit(authentication.getName(),request.amountPaise()));
    }
}
