package com.banking.backed.security.service;

import com.banking.backed.admin.entity.Admin;
import com.banking.backed.admin.enums.Role;
import com.banking.backed.admin.repository.AdminRepository;
import com.banking.backed.security.dto.AuthResponse;
import com.banking.backed.security.dto.LoginRequest;
import com.banking.backed.security.dto.RegisterRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final CustomAdminDetailsService userDetailsService;
    private final JwtService jwtService;

    public AuthResponse register(RegisterRequest request) {
        if (adminRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }
        if (adminRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        Role role = request.getRole() == null ? Role.ROLE_ADMIN : request.getRole();
        Admin admin = Admin.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .mobileNumber(request.getMobileNumber())
                .role(role)
                .active(true)
                .build();
        Admin savedAdmin = adminRepository.save(admin);
        UserDetails userDetails = userDetailsService.loadUserByUsername(savedAdmin.getUsername());
        String token = jwtService.generateToken(userDetails);

        return toAuthResponse(savedAdmin, token);
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        Admin admin = adminRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BadCredentialsException("Invalid username or password"));
        UserDetails userDetails = userDetailsService.loadUserByUsername(admin.getUsername());
        String token = jwtService.generateToken(userDetails);

        return toAuthResponse(admin, token);
    }

    private AuthResponse toAuthResponse(Admin admin, String token) {
        return AuthResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .adminId(admin.getAdminId())
                .username(admin.getUsername())
                .role(admin.getRole())
                .build();
    }
}
