package com.pkafokam.application.dto;
public record UserResponse(
        Long id,
        String email,
        String fullName,
        String token
) {}