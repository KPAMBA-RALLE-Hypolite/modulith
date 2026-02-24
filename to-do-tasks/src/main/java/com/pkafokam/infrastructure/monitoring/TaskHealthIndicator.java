package com.pkafokam.infrastructure.monitoring;


import com.pkafokam.domain.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TaskHealthIndicator implements HealthIndicator {

    private final TaskRepository taskRepository;

    private static final int MAX_TASKS = 10000;

    @Override
    public Health health() {

        long totalTasks = taskRepository.findAll().size();

        if (totalTasks > MAX_TASKS) {
            return Health.down()
                    .withDetail("error", "Task storage quota exceeded")
                    .withDetail("totalTasks", totalTasks)
                    .build();
        }

        return Health.up()
                .withDetail("totalTasks", totalTasks)
                .withDetail("quota", MAX_TASKS)
                .build();
    }
}
