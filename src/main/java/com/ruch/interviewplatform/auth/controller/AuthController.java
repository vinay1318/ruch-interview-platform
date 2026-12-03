package com.ruch.interviewplatform.auth.controller;

import com.ruch.interviewplatform.auth.dto.RegistrationRequest;
import com.ruch.interviewplatform.auth.dto.RegistrationResponse;
import com.ruch.interviewplatform.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegistrationResponse> userRegistration(@RequestBody @Valid RegistrationRequest request){

        RegistrationResponse response = authService.registerUser(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }















}
