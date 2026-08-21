package com.demofullstack.orderManagement.controller;

import org.springframework.web.bind.annotation.*;

import com.demofullstack.orderManagement.dto.LoginRequest;
import com.demofullstack.orderManagement.dto.LoginResponse;
import com.demofullstack.orderManagement.service.JwtService;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        // Temporary hard-coded credentials for testing
        if (!"admin".equals(request.getUsername())
                || !"admin123".equals(request.getPassword())) {

            throw new RuntimeException(
                    "Invalid username or password"
            );
        }

        String token =
                jwtService.generateToken(
                        request.getUsername()
                );

        return new LoginResponse(token);
    }
}
