package com.pkafokam.infrastructure.persistence;

import com.pkafokam.domain.Task;
import com.pkafokam.domain.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class TaskRepositoryAdapter implements TaskRepository{

    private final JpaTaskRepository jpaRepository;

    public Task save(Task task) {
        return jpaRepository.save(task);
    }

    public Optional<Task> findById(Long id) {
        return jpaRepository.findById(id);
    }

    public List<Task> findByUserId(Long userId) {
        return jpaRepository.findByUserId(userId);
    }

    public void delete(Task task) {
        jpaRepository.delete(task);
    }

    public List<Task> findAll() {
        return jpaRepository.findAll();
    }
}
