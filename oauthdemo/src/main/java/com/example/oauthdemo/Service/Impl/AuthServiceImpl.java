package com.example.oauthdemo.Service.Impl;

import com.example.oauthdemo.Entity.ProviderType;
import com.example.oauthdemo.Entity.User;
import com.example.oauthdemo.Payloads.LoginRequest;
import com.example.oauthdemo.Payloads.LoginResponse;
import com.example.oauthdemo.Payloads.SignupRequest;
import com.example.oauthdemo.Payloads.SignupResponse;
import com.example.oauthdemo.Repository.UserRepo;
import com.example.oauthdemo.Security.JwtUtil;
import com.example.oauthdemo.Service.AuthService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepo userRepo;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Override
    @Transactional
    public SignupResponse createUser(SignupRequest signupRequest) {
        User newUser = User.builder()
                .name(signupRequest.getName())
                .email(signupRequest.getEmail())
                .password(passwordEncoder.encode(signupRequest.getPassword()))
                .createdAt(LocalDateTime.now())
                .providerType(ProviderType.LOCAL)
                .build();
        userRepo.save(newUser);
        return convertToSignupResponse(newUser);
    }

    private SignupResponse convertToSignupResponse(User newUser) {
        return SignupResponse.builder()
                .name(newUser.getName())
                .email(newUser.getEmail())
                .createdAt(newUser.getCreatedAt())
                .build();
    }

    @Override
    @Transactional
    public LoginResponse loginUser(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String email = authentication.getName();
        User existingUser = userRepo.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Email not found")
        );

        String token = jwtUtil.generateToken(existingUser.getEmail());
        return LoginResponse.builder()
                .email(existingUser.getEmail())
                .token(token)
                .createdAt(LocalDateTime.now())
                .build();
    }

    @Override
    public List<SignupResponse> getAllUser() {
        List<User> userList = userRepo.findAll();

        return userList.stream()
                .map(
                        item -> convertToSignupResponse(item)
                ).toList();
    }
}
