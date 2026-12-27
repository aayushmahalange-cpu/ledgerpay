package com.project.ledgerpay.service;

import com.project.ledgerpay.dto.RegisterRequest;
import com.project.ledgerpay.dto.RegisterResponse;
import com.project.ledgerpay.entity.User;
import com.project.ledgerpay.entity.Wallet;
import com.project.ledgerpay.exception.ConflictException;
import com.project.ledgerpay.repository.UserRepository;
import com.project.ledgerpay.repository.WalletRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository,WalletRepository walletRepository, PasswordEncoder passwordEncoder){
        this.userRepository=userRepository;
        this.walletRepository=walletRepository;
        this.passwordEncoder=passwordEncoder;
    }

    @Transactional
    public RegisterResponse register(RegisterRequest request){
        String email=request.email().toLowerCase();
        if(userRepository.existsByEmail(email)){
            throw new ConflictException("Email already registered");
        }
        String hash=passwordEncoder.encode(request.password());
        User user=userRepository.save(new User(email,hash));
        Wallet wallet=walletRepository.save(new Wallet(user));
        return new RegisterResponse(user.getId(),user.getEmail(),wallet.getId());
    }


}
