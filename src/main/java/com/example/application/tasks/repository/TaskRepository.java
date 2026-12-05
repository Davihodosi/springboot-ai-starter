package com.example.application.tasks.repository;

import com.example.application.tasks.model.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {

    Optional<Task> findByIdAndOwner_Username(UUID id, String username);

    Page<Task> findAllByOwner_Username(String username, Pageable pageable);
}
