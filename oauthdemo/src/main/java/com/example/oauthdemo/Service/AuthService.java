package com.example.oauthdemo.Service;

import com.example.oauthdemo.Payloads.LoginRequest;
import com.example.oauthdemo.Payloads.LoginResponse;
import com.example.oauthdemo.Payloads.SignupRequest;
import com.example.oauthdemo.Payloads.SignupResponse;

import java.util.List;

public interface AuthService {
    SignupResponse createUser(SignupRequest signupRequest);
    LoginResponse loginUser(LoginRequest loginRequest);
    List<SignupResponse> getAllUser();
}
