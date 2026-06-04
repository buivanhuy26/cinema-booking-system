package com.example.cinema_booking_system.service;

import com.example.cinema_booking_system.dto.AuthResponse;
import com.example.cinema_booking_system.dto.LoginRequest;
import com.example.cinema_booking_system.dto.RegisterRequest;
import com.example.cinema_booking_system.entity.User;
import com.example.cinema_booking_system.enums.Role;
import com.example.cinema_booking_system.repository.UserRepository;
import com.example.cinema_booking_system.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final JwtService jwtService;

    public AuthResponse register(RegisterRequest request) {

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(request.getPassword())
                .phone(request.getPhone())
                .role(Role.USER)
                .build();

        userRepository.save(user);

        String token = jwtService.generateToken(user.getEmail());

        return new AuthResponse(token);
    }

    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Email not found"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtService.generateToken(user.getEmail());

        return new AuthResponse(token);
    }
}