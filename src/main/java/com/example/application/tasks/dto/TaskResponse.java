package com.example.application.tasks.dto;

import com.example.application.tasks.model.Task;

import java.time.Instant;
import java.util.UUID;

public record TaskResponse(UUID id, String title, boolean completed, Instant createdAt, long version) {
    public static TaskResponse from(Task task) {
        return new TaskResponse(task.getId(), task.getTitle(), task.isCompleted(), task.getCreatedAt(), task.getVersion());
    }
}
