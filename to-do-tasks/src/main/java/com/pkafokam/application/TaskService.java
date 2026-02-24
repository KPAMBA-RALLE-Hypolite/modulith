package com.pkafokam.application;

import com.pkafokam.domain.Task;
import com.pkafokam.domain.TaskRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final MeterRegistry meterRegistry;

    private Counter taskCreatedCounter;

    @PostConstruct
    void initMetrics() {
        this.taskCreatedCounter = Counter.builder("tasks.created")
                .description("Nombre total de tâches créées")
                .register(meterRegistry);
    }

    public Task createTask(String title, String description, Long userId) {

        Task task = Task.builder()
                .title(title)
                .description(description)
                .completed(false)
                .userId(userId)
                .build();

        Task savedTask = taskRepository.save(task);

        // 🔥 incrémentation métrique
        taskCreatedCounter.increment();

        return savedTask;
    }

    public List<Task> getUserTasks(Long userId) {
        return taskRepository.findByUserId(userId);
    }

    public void completeTask(Long taskId, Long userId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!task.getUserId().equals(userId)) {
            throw new RuntimeException("Unauthorized access");
        }

        task.markAsCompleted();
        taskRepository.save(task);
    }
}
