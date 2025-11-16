package org.example.portfolioapi.controller;


import org.example.portfolioapi.dto.request.AuthRequest;
import org.example.portfolioapi.dto.response.AuthResponse;
import org.example.portfolioapi.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.example.portfolioapi.entity.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(@RequestBody User user) {
        String token = authService.register(user);
        return new AuthResponse(token);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        String token = authService.login(request.getUsername(), request.getPassword());
        return new AuthResponse(token);
    }
}
