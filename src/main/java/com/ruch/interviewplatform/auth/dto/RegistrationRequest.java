package com.ruch.interviewplatform.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegistrationRequest(

        @NotBlank
        @Email
        String email,
        @NotBlank
        @Size(min = 8)
        String password

) {
}
