package com.ruch.interviewplatform.auth.service;

import com.ruch.interviewplatform.auth.dto.RegistrationRequest;
import com.ruch.interviewplatform.auth.dto.RegistrationResponse;
import com.ruch.interviewplatform.shared.exception.ResourceConflictException;
import com.ruch.interviewplatform.user.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public RegistrationResponse registerUser(RegistrationRequest request) {

        if(userRepository.existsByEmail(request.email())){
            throw new ResourceConflictException("Email is already registered");
        }





        return null;
    }
}
