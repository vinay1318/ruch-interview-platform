package com.ruch.interviewplatform.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegistrationRequest(

        @NotBlank
        @Pattern(
                regexp = "^(?!.*\\.\\.)[A-Za-z0-9](?:[A-Za-z0-9._+-]*[A-Za-z0-9])?@[A-Za-z0-9](?:[A-Za-z0-9-]*[A-Za-z0-9])?(?:\\.[A-Za-z]{2,})+$",
                message = "Please provide a valid email address"
        )
        String email,
        @NotBlank
        @Size(min = 8)
        String password

) {
}
