package com.project.ledgerpay.service;

import com.project.ledgerpay.dto.LoginRequest;
import com.project.ledgerpay.dto.LoginResponse;
import com.project.ledgerpay.dto.RegisterRequest;
import com.project.ledgerpay.dto.RegisterResponse;
import com.project.ledgerpay.entity.User;
import com.project.ledgerpay.entity.Wallet;
import com.project.ledgerpay.exception.ConflictException;
import com.project.ledgerpay.repository.UserRepository;
import com.project.ledgerpay.repository.WalletRepository;
import com.project.ledgerpay.security.JWTUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private static final long TOKEN_MINUTES =60;

    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JWTUtil jwtUtil;

    public AuthService(UserRepository userRepository,WalletRepository walletRepository, PasswordEncoder passwordEncoder,AuthenticationManager authenticationManager,
                       JWTUtil jwtUtil){
        this.userRepository=userRepository;
        this.walletRepository=walletRepository;
        this.passwordEncoder=passwordEncoder;
        this.authenticationManager=authenticationManager;
        this.jwtUtil=jwtUtil;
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

    public LoginResponse login(LoginRequest request){
        UsernamePasswordAuthenticationToken authToken=
                new UsernamePasswordAuthenticationToken(request.email().toLowerCase(), request.password());

        Authentication authResult=authenticationManager.authenticate(authToken);
        return new LoginResponse(jwtUtil.generateToken(authResult.getName(),TOKEN_MINUTES));
    }
}
