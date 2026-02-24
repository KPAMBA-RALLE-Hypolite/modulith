package com.pkafokam.application.dto;


public record RegisterUserRequest(
        String email,
        String password,
        String firstName,
        String lastName
) {}
