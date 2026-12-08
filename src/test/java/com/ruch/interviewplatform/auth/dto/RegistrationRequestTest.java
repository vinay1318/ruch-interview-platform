package com.ruch.interviewplatform.auth.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;


public class RegistrationRequestTest {


    private final ValidatorFactory factory = Validation.buildDefaultValidatorFactory();

    private final Validator validator = factory.getValidator();



    @Test
    public void isValidEmailFormat(){

        RegistrationRequest request = new RegistrationRequest("vinay@gmail.com","123445678");

        Set<ConstraintViolation<RegistrationRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());

    }

    @Test
    public void shouldRejectEmailWithoutAtSymbol(){

        RegistrationRequest request = new RegistrationRequest("user.example","12345567899");

        Set<ConstraintViolation<RegistrationRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());

        ConstraintViolation<RegistrationRequest> violation = violations.iterator().next();

        assertEquals("email",violation.getPropertyPath().toString());

    }

    @Test
    public void shouldRejectEmailWithoutDomainExtension(){

        RegistrationRequest request = new RegistrationRequest("user@example","123456789");

        Set<ConstraintViolation<RegistrationRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());

        ConstraintViolation<RegistrationRequest> violation = violations.iterator().next();

        assertEquals("email",violation.getPropertyPath().toString());

    }
}
