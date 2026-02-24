package com.pkafokam.domain;


import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository{
    Optional<User> findByEmail(String email);
    User save(User user);
    boolean existsByEmail(String email);
    }

