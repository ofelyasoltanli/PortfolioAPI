package org.example.portfolioapi.service;

import org.example.portfolioapi.entity.User;
import org.example.portfolioapi.repository.UserRepository;
import org.example.portfolioapi.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // REGISTER
    public String register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword())); // entity User
        userRepository.save(user); // entity User
        return jwtUtil.generateToken(user.getUsername()); // user.getUsername() String qaytarır
    }

    // LOGIN
    public String login(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found")); // entity User

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtUtil.generateToken(user.getUsername());
    }
}
