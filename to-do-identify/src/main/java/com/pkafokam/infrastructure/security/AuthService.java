package com.pkafokam.infrastructure.security;

import com.pkafokam.application.dto.RegisterUserRequest;
import com.pkafokam.application.dto.UserResponse;
import com.pkafokam.domain.Role;
import com.pkafokam.domain.User;
import com.pkafokam.domain.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public UserResponse register(RegisterUserRequest request) {
        userRepository.findByEmail(request.email())
                .ifPresent(user -> {
                    throw new IllegalArgumentException("Email already in use");
                });
        String encodedPassword = passwordEncoder.encode(request.password());

        User user = new User(
                request.email(),
                encodedPassword,
                request.firstName() + " " + request.lastName(),
                Role.USER
        );
        User savedUser = userRepository.save(user);

        String token = jwtUtils.generateToken(savedUser.getEmail());
        return new UserResponse(
                savedUser.getId(),
                savedUser.getEmail(),
                savedUser.getFullName(),
                token
        );
    }
    public UserResponse login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        String token = jwtUtils.generateToken(user.getEmail());

        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getFullName(),
                token
        );
    }
}
