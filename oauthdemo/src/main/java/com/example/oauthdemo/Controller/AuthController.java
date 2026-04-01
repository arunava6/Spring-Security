package com.example.oauthdemo.Controller;

import com.example.oauthdemo.Payloads.LoginRequest;
import com.example.oauthdemo.Payloads.LoginResponse;
import com.example.oauthdemo.Payloads.SignupRequest;
import com.example.oauthdemo.Payloads.SignupResponse;
import com.example.oauthdemo.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<SignupResponse> userSignUp(@RequestBody SignupRequest signupRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.createUser(signupRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(@RequestBody LoginRequest loginRequest) {
        return ResponseEntity.status(HttpStatus.OK).body(authService.loginUser(loginRequest));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllUser() {
        return ResponseEntity.status(HttpStatus.OK).body(authService.getAllUser());
    }

}
