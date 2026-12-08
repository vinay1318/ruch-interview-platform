package com.ruch.interviewplatform.auth.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;


 class RegistrationRequestTest {


    private static final ValidatorFactory factory = Validation.buildDefaultValidatorFactory();

    private final Validator validator = factory.getValidator();

    @AfterAll
    static void closeValidatorFactory() {
        factory.close();
    }



    @Test
    public void shouldAcceptValidEmail(){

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

    @Test
    void shouldRejectEmailWithConsecutiveDots(){

        RegistrationRequest request = new RegistrationRequest("use...r@gmail.com","1234567789");

        Set<ConstraintViolation<RegistrationRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());

        ConstraintViolation<RegistrationRequest> violation = violations.iterator().next();

        assertEquals("email",violation.getPropertyPath().toString());


    }

    @Test
    void shouldAcceptEmailWithDotInLocalPart(){

        RegistrationRequest request = new RegistrationRequest("user.dev@gmail.com","1234567799");

        Set<ConstraintViolation<RegistrationRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());


    }

}
