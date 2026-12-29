package com.project.ledgerpay.service;

import com.project.ledgerpay.entity.User;
import com.project.ledgerpay.entity.Wallet;
import com.project.ledgerpay.exception.ConflictException;
import com.project.ledgerpay.exception.NotFoundException;
import com.project.ledgerpay.repository.UserRepository;
import com.project.ledgerpay.repository.WalletRepository;
import org.hibernate.annotations.NotFound;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository){
        this.walletRepository=walletRepository;
    }

    public Wallet getMyWallet(String email){
        return walletRepository.findByUserEmail(email).orElseThrow(()->new NotFoundException("Wallet not found"));
    }
}
