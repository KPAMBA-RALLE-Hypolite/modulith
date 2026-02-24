package com.pkafokam.infrastructure.web;

import com.pkafokam.application.CreateTaskRequest;
import com.pkafokam.application.TaskService;
import com.pkafokam.domain.Task;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor

public class TaskController {
    private final TaskService taskService;

    @Operation(summary = "Créer une nouvelle tâche")
    @PostMapping
    public Task createTask(@RequestBody CreateTaskRequest request,
                           @AuthenticationPrincipal(expression = "id") Long userId) {

        return taskService.createTask(
                request.title(),
                request.description(),
                userId
        );
    }

    @Operation(summary = "Lister les tâches de l'utilisateur")
    @GetMapping
    public List<Task> getUserTasks(
            @AuthenticationPrincipal(expression = "id") Long userId) {

        return taskService.getUserTasks(userId);
    }

    @Operation(summary = "Marquer une tâche comme terminée")
    @PatchMapping("/{id}/complete")
    public void completeTask(@PathVariable Long id,
                             @AuthenticationPrincipal(expression = "id") Long userId) {

        taskService.completeTask(id, userId);
    }


}
