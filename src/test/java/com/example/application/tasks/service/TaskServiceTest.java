package com.example.application.tasks.service;

import com.example.application.auth.model.AccountUser;
import com.example.application.auth.repository.AccountUserRepository;
import com.example.application.tasks.dto.CreateTaskRequest;
import com.example.application.tasks.dto.TaskResponse;
import com.example.application.tasks.model.Task;
import com.example.application.tasks.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private AccountUserRepository accountUserRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void createTrimsTitleAndPersistsTask() {
        AccountUser owner = new AccountUser("user", "hash", "USER");
        when(accountUserRepository.findByUsername("user")).thenReturn(Optional.of(owner));
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TaskResponse response = taskService.create(new CreateTaskRequest("  Write tests  "), "user");

        assertEquals("Write tests", response.title());
        verify(taskRepository).save(any(Task.class));
    }

    @Test
    void findByIdThrowsWhenTaskDoesNotExist() {
        UUID id = UUID.randomUUID();
        when(taskRepository.findByIdAndOwner_Username(id, "user")).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> taskService.findById(id, "user"));
    }

    @Test
    void findAllMapsRepositoryResults() {
        AccountUser owner = new AccountUser("user", "hash", "USER");
        Task task = new Task("A task", owner);
        when(taskRepository.findAllByOwner_Username(eq("user"), any(org.springframework.data.domain.Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(task)));

        var result = taskService.findAll(PageRequest.of(0, 10), "user");

        assertEquals(1, result.getTotalElements());
        assertEquals("A task", result.getContent().get(0).title());
    }

    @Test
    void updateChangesTaskFields() {
        UUID id = UUID.randomUUID();
        Task task = new Task("Before", new AccountUser("user", "hash", "USER"));
        when(taskRepository.findByIdAndOwner_Username(id, "user")).thenReturn(Optional.of(task));

        TaskResponse response = taskService.update(id,
                new com.example.application.tasks.dto.UpdateTaskRequest("After", true), "user");

        assertEquals("After", response.title());
        assertTrue(response.completed());
    }

    @Test
    void deleteRemovesExistingTask() {
        UUID id = UUID.randomUUID();
        Task task = new Task("Delete me", new AccountUser("user", "hash", "USER"));
        when(taskRepository.findByIdAndOwner_Username(id, "user")).thenReturn(Optional.of(task));

        taskService.delete(id, "user");

        verify(taskRepository).delete(task);
    }

}
