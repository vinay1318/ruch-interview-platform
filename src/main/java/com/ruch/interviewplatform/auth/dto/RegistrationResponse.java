package com.ruch.interviewplatform.auth.dto;

import com.ruch.interviewplatform.user.entity.AccountStatus;
import com.ruch.interviewplatform.user.entity.UserRole;

public record RegistrationResponse(
        Long id,
        String email,
        UserRole role,
        AccountStatus accountStatus
) {
}
