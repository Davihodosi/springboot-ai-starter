package com.example.application.tasks.controller;

import com.example.application.tasks.dto.CreateTaskRequest;
import com.example.application.tasks.dto.TaskResponse;
import com.example.application.tasks.dto.UpdateTaskRequest;
import com.example.application.tasks.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse create(@Valid @RequestBody CreateTaskRequest request, Principal principal) {
        return taskService.create(request, principal.getName());
    }

    @GetMapping
    public Page<TaskResponse> findAll(@PageableDefault(size = 20) Pageable pageable, Principal principal) {
        return taskService.findAll(pageable, principal.getName());
    }

    @GetMapping("/{id}")
    public TaskResponse findById(@PathVariable UUID id, Principal principal) {
        return taskService.findById(id, principal.getName());
    }

    @PutMapping("/{id}")
    public TaskResponse update(@PathVariable UUID id, @Valid @RequestBody UpdateTaskRequest request,
                               Principal principal) {
        return taskService.update(id, request, principal.getName());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id, Principal principal) {
        taskService.delete(id, principal.getName());
    }
}
