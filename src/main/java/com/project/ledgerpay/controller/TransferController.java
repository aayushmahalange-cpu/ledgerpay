package com.project.ledgerpay.controller;


import com.project.ledgerpay.dto.TransferRequest;
import com.project.ledgerpay.dto.TransferResponse;
import com.project.ledgerpay.service.TransferService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Transfers", description = "Send money to another wallet")
@RestController
@RequestMapping("/api/transfers")
public class TransferController {

    private final TransferService transferService;
    public TransferController(TransferService transferService){
        this.transferService=transferService;
    }

    @Operation(summary="Send money",description ="422 if you don't have enough balance")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransferResponse transfer(Authentication authentication,@Valid @RequestBody TransferRequest request){
        return TransferResponse.from(transferService.transfer(
                authentication.getName(),request.toWalletId(),request.amountPaise()
        ));
    }
}
