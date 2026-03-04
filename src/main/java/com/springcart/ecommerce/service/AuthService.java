package com.springcart.ecommerce.service;

import com.springcart.ecommerce.dto.AuthDtos;
import com.springcart.ecommerce.entity.Role;
import com.springcart.ecommerce.entity.User;
import com.springcart.ecommerce.exception.BadRequestException;
import com.springcart.ecommerce.repository.UserRepository;
import com.springcart.ecommerce.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthDtos.AuthResponse register(AuthDtos.RegisterRequest req) {
        if (userRepository.existsByEmail(req.email())) {
            throw new BadRequestException("Email already registered");
        }

        Role role = req.role() == null ? Role.ROLE_CUSTOMER : req.role();
        User user = userRepository.save(User.builder()
                .fullName(req.fullName())
                .email(req.email())
                .password(passwordEncoder.encode(req.password()))
                .role(role)
                .build());

        String token = jwtService.generateToken(
                org.springframework.security.core.userdetails.User.withUsername(user.getEmail())
                        .password(user.getPassword())
                        .authorities(user.getRole().name())
                        .build(),
                Map.of("role", user.getRole().name())
        );

        return new AuthDtos.AuthResponse(token, user.getEmail(), user.getRole());
    }

    public AuthDtos.AuthResponse login(AuthDtos.LoginRequest req) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.email(), req.password()));
        User user = userRepository.findByEmail(req.email()).orElseThrow(() -> new BadRequestException("Invalid credentials"));
        String token = jwtService.generateToken(
                org.springframework.security.core.userdetails.User.withUsername(user.getEmail())
                        .password(user.getPassword())
                        .authorities(user.getRole().name())
                        .build(),
                Map.of("role", user.getRole().name())
        );
        return new AuthDtos.AuthResponse(token, user.getEmail(), user.getRole());
    }
}
