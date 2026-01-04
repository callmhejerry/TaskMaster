package com.jerressy.taskmaster.dto;

import com.jerressy.taskmaster.entity.TaskPriority;

import java.time.LocalDateTime;

public record TaskRequestDTO(
        String title,
        String description,
        LocalDateTime dueDate,
        TaskPriority priority
) { }
