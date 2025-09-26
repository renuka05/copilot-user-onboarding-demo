package com.example.useronboarding.controller;

import com.example.useronboarding.dto.RegistrationRequest;
import com.example.useronboarding.dto.RegistrationResponse;
import com.example.useronboarding.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<RegistrationResponse> register(@Valid @RequestBody RegistrationRequest request) {
        userService.registerUser(request);
        return ResponseEntity.ok(new RegistrationResponse("Registration successful. Awaiting admin approval."));
    }
}

