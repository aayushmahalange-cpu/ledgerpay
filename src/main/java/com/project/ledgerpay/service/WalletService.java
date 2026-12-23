package com.project.ledgerpay.service;

import com.project.ledgerpay.entity.Wallet;
import com.project.ledgerpay.repository.WalletRepository;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository){
        this.walletRepository=walletRepository;
    }

    public Wallet createWallet(Long userId){
        return walletRepository.save(new Wallet(userId));
    }

    public Wallet getWallet(Long id){
        return walletRepository.findById(id).orElseThrow(()->new NoSuchElementException("Wallet not found: "+ id));
    }
}
