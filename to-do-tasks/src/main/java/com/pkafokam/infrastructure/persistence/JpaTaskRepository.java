package com.pkafokam.infrastructure.persistence;

import com.pkafokam.domain.Task;
import com.pkafokam.domain.TaskRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaTaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUserId(Long userId);
}
