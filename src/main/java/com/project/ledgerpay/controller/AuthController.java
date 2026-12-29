package com.project.ledgerpay.controller;


import com.project.ledgerpay.dto.LoginRequest;
import com.project.ledgerpay.dto.LoginResponse;
import com.project.ledgerpay.dto.RegisterRequest;
import com.project.ledgerpay.dto.RegisterResponse;
import com.project.ledgerpay.service.AuthService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Tag(name="Auth",description="Register and log in")
@RestController
@RequestMapping ("/api/auth")
public class AuthController {

    private final AuthService authService;
    public AuthController(AuthService authService){
        this.authService=authService;
    }
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RegisterResponse register(@Valid @RequestBody RegisterRequest request){
        return authService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request){
        return authService.login(request);
    }

}
