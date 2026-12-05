package com.ruch.interviewplatform.auth.service;

import com.ruch.interviewplatform.auth.dto.RegistrationRequest;
import com.ruch.interviewplatform.auth.dto.RegistrationResponse;
import com.ruch.interviewplatform.shared.exception.ResourceConflictException;
import com.ruch.interviewplatform.user.entity.User;
import com.ruch.interviewplatform.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import static com.ruch.interviewplatform.user.entity.AccountStatus.ACTIVE;
import static com.ruch.interviewplatform.user.entity.UserRole.LEARNER;

@Service
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository , PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public RegistrationResponse registerUser(RegistrationRequest request) {

        if(userRepository.existsByEmail(request.email())){
            throw new ResourceConflictException("Email is already registered");
        }

        String hashedPassword = passwordEncoder.encode(request.password());

        User user = new User();
        user.setEmail(request.email());
        user.setPasswordHash(hashedPassword);
        user.setRole(LEARNER);
        user.setAccountStatus(ACTIVE);

        User savedUser = userRepository.save(user);


        return new RegistrationResponse(savedUser.getUserId(), savedUser.getEmail(), savedUser.getRole(), savedUser.getAccountStatus());
    }
}
