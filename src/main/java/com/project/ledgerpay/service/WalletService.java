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
    private final UserRepository userRepository;

    public WalletService(WalletRepository walletRepository,UserRepository userRepository){
        this.walletRepository=walletRepository;
        this.userRepository=userRepository;
    }

    public Wallet createWallet(Long userId){
        User user=userRepository.findById(userId).orElseThrow(()->new NotFoundException("User not found: "+userId));
        if(walletRepository.existsByUser(user)){
            throw new ConflictException("User already has a wallet");
        }
        return walletRepository.save(new Wallet(user));
    }

    public Wallet getWallet(Long id){
        return walletRepository.findById(id).orElseThrow(()->new NotFoundException("Wallet not found: "+ id));
    }
}
