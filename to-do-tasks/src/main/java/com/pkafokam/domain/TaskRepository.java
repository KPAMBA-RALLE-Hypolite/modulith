package com.pkafokam.domain;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


public interface TaskRepository{
    Task save(Task task);

    Optional<Task> findById(Long id);
    List<Task> findAll();

    List<Task> findByUserId(Long userId);

    void delete(Task task);
}
