package com.example.application.tasks.service;

import com.example.application.auth.model.AccountUser;
import com.example.application.auth.repository.AccountUserRepository;
import com.example.application.tasks.dto.CreateTaskRequest;
import com.example.application.tasks.dto.TaskResponse;
import com.example.application.tasks.dto.UpdateTaskRequest;
import com.example.application.tasks.model.Task;
import com.example.application.tasks.repository.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class TaskService {

    private final TaskRepository taskRepository;
    private final AccountUserRepository accountUserRepository;

    public TaskService(TaskRepository taskRepository, AccountUserRepository accountUserRepository) {
        this.taskRepository = taskRepository;
        this.accountUserRepository = accountUserRepository;
    }

    public TaskResponse create(CreateTaskRequest request, String username) {
        AccountUser owner = accountUserRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Authenticated account is no longer available"));
        Task task = taskRepository.save(new Task(request.title().trim(), owner));
        return TaskResponse.from(task);
    }

    @Transactional(readOnly = true)
    public Page<TaskResponse> findAll(Pageable pageable, String username) {
        return taskRepository.findAllByOwner_Username(username, pageable).map(TaskResponse::from);
    }

    @Transactional(readOnly = true)
    public TaskResponse findById(UUID id, String username) {
        return TaskResponse.from(getTask(id, username));
    }

    public TaskResponse update(UUID id, UpdateTaskRequest request, String username) {
        Task task = getTask(id, username);
        task.rename(request.title().trim());
        task.markCompleted(request.completed());
        return TaskResponse.from(task);
    }

    public void delete(UUID id, String username) {
        taskRepository.delete(getTask(id, username));
    }

    private Task getTask(UUID id, String username) {
        return taskRepository.findByIdAndOwner_Username(id, username)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }
}
